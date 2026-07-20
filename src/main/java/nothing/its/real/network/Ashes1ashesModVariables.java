package nothing.its.real.network;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.client.Minecraft;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.saveddata.SavedData;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.attachment.IAttachmentHolder;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import nothing.its.real.Ashes1ashesMod;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Optional;
import java.util.function.Supplier;

public class Ashes1ashesModVariables {
    public static final DeferredRegister<AttachmentType<?>> ATTACHMENTS =
            DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, Ashes1ashesMod.MODID);

    public static final Supplier<AttachmentType<PlayerVariables>> PLAYER_VARIABLES =
            ATTACHMENTS.register("player_variables", () ->
                    AttachmentType.builder(PlayerVariables::new)
                            .serialize(PlayerVariables.CODEC)
                            .copyOnDeath()
                            .build()
            );

    public static void registerPayloads(RegisterPayloadHandlersEvent event) {
        event.registrar("1")
                .playToClient(SavedDataSyncPayload.TYPE, SavedDataSyncPayload.STREAM_CODEC, SavedDataSyncPayload::handle)
                .playToClient(PlayerVariablesSyncPayload.TYPE, PlayerVariablesSyncPayload.STREAM_CODEC, PlayerVariablesSyncPayload::handle);
    }

    public static PlayerVariables getPlayerVariables(Entity entity) {
        if (entity instanceof IAttachmentHolder holder) {
            return holder.getData(PLAYER_VARIABLES);
        }
        return new PlayerVariables();
    }

    public record SavedDataSyncPayload(int dataType, @Nullable CompoundTag data) implements CustomPacketPayload {
        public static final Type<SavedDataSyncPayload> TYPE = new Type<>(
                ResourceLocation.fromNamespaceAndPath(Ashes1ashesMod.MODID, "saved_data_sync")
        );

        public static final StreamCodec<RegistryFriendlyByteBuf, SavedDataSyncPayload> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.VAR_INT,
                SavedDataSyncPayload::dataType,
                ByteBufCodecs.OPTIONAL_COMPOUND_TAG,
                payload -> Optional.ofNullable(payload.data()),
                (dataType, optional) -> new SavedDataSyncPayload(dataType, optional.orElse(null))
        );

        @Override
        public Type<? extends CustomPacketPayload> type() {
            return TYPE;
        }

        public static void handle(SavedDataSyncPayload message, IPayloadContext context) {
            context.enqueueWork(() -> {
                if (message.data() == null) {
                    return;
                }
                if (message.dataType() == 0) {
                    MapVariables data = new MapVariables();
                    data.read(message.data());
                    MapVariables.clientSide = data;
                } else {
                    WorldVariables data = new WorldVariables();
                    data.read(message.data());
                    WorldVariables.clientSide = data;
                }
            });
        }
    }

    public record PlayerVariablesSyncPayload(CompoundTag data, int targetEntityId) implements CustomPacketPayload {
        public static final Type<PlayerVariablesSyncPayload> TYPE = new Type<>(
                ResourceLocation.fromNamespaceAndPath(Ashes1ashesMod.MODID, "player_variables_sync")
        );

        public static final StreamCodec<RegistryFriendlyByteBuf, PlayerVariablesSyncPayload> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.TRUSTED_COMPOUND_TAG,
                PlayerVariablesSyncPayload::data,
                ByteBufCodecs.VAR_INT,
                PlayerVariablesSyncPayload::targetEntityId,
                PlayerVariablesSyncPayload::new
        );

        @Override
        public Type<? extends CustomPacketPayload> type() {
            return TYPE;
        }

        public static void handle(PlayerVariablesSyncPayload message, IPayloadContext context) {
            context.enqueueWork(() -> {
                if (Minecraft.getInstance().level == null) {
                    return;
                }
                Entity entity = Minecraft.getInstance().level.getEntity(message.targetEntityId());
                if (entity == null) {
                    return;
                }
                PlayerVariables variables = getPlayerVariables(entity);
                variables.readNBT(message.data());
            });
        }
    }

    public static class PlayerVariables {
        public static final Codec<PlayerVariables> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                Codec.DOUBLE.fieldOf("PlayerEntra").forGetter(v -> v.PlayerEntra),
                Codec.DOUBLE.fieldOf("PlayerEntraBloque").forGetter(v -> v.PlayerEntraBloque),
                Codec.DOUBLE.fieldOf("playerPosicionX").forGetter(v -> v.playerPosicionX),
                Codec.DOUBLE.fieldOf("playerPosicionY").forGetter(v -> v.playerPosicionY),
                Codec.DOUBLE.fieldOf("playerPosicionZ").forGetter(v -> v.playerPosicionZ)
        ).apply(instance, (a, b, c, d, e) -> {
            PlayerVariables pv = new PlayerVariables();
            pv.PlayerEntra = a;
            pv.PlayerEntraBloque = b;
            pv.playerPosicionX = c;
            pv.playerPosicionY = d;
            pv.playerPosicionZ = e;
            return pv;
        }));

        public double PlayerEntra = 0.0;
        public double PlayerEntraBloque = 0.0;
        public double playerPosicionX = 0.0;
        public double playerPosicionY = 0.0;
        public double playerPosicionZ = 0.0;

        public void syncPlayerVariables(Entity entity) {
            if (entity instanceof ServerPlayer serverPlayer) {
                CompoundTag nbt = (CompoundTag) this.writeNBT();
                PacketDistributor.sendToPlayersInDimension(
                        serverPlayer.serverLevel(),
                        new PlayerVariablesSyncPayload(nbt, entity.getId())
                );
            }
        }

        public Tag writeNBT() {
            CompoundTag nbt = new CompoundTag();
            nbt.putDouble("PlayerEntra", this.PlayerEntra);
            nbt.putDouble("PlayerEntraBloque", this.PlayerEntraBloque);
            nbt.putDouble("playerPosicionX", this.playerPosicionX);
            nbt.putDouble("playerPosicionY", this.playerPosicionY);
            nbt.putDouble("playerPosicionZ", this.playerPosicionZ);
            return nbt;
        }

        public void readNBT(Tag tag) {
            if (tag == null) {
                return;
            }
            CompoundTag nbt = (CompoundTag) tag;
            this.PlayerEntra = nbt.getDouble("PlayerEntra");
            this.PlayerEntraBloque = nbt.getDouble("PlayerEntraBloque");
            this.playerPosicionX = nbt.getDouble("playerPosicionX");
            this.playerPosicionY = nbt.getDouble("playerPosicionY");
            this.playerPosicionZ = nbt.getDouble("playerPosicionZ");
        }
    }

    public static class MapVariables extends SavedData {
        public static final String DATA_NAME = "ashes1ashes_mapvars";
        public double tiempoSonidos = 0.0;
        public double tiempoSpawn = 0.0;
        public double tiempoNoche = 0.0;
        public double tiempoEntidades = 0.0;
        public double tiempoEstructuras = 0.0;
        public double spawnNGlobal = 0.0;
        public double tiempoRompeVidrios = 0.0;
        static MapVariables clientSide = new MapVariables();

        public static MapVariables load(CompoundTag tag) {
            MapVariables data = new MapVariables();
            data.read(tag);
            return data;
        }

        public void read(CompoundTag nbt) {
            if (nbt == null) {
                return;
            }
            this.tiempoSonidos = nbt.getDouble("tiempoSonidos");
            this.tiempoSpawn = nbt.getDouble("tiempoSpawn");
            this.tiempoNoche = nbt.getDouble("tiempoNoche");
            this.tiempoEntidades = nbt.getDouble("tiempoEntidades");
            this.tiempoEstructuras = nbt.getDouble("tiempoEstructuras");
            this.spawnNGlobal = nbt.getDouble("spawnNGlobal");
            this.tiempoRompeVidrios = nbt.getDouble("tiempoRompeVidrios");
        }

        @Override
        public CompoundTag save(CompoundTag nbt, HolderLookup.Provider provider) {
            nbt.putDouble("tiempoSonidos", this.tiempoSonidos);
            nbt.putDouble("tiempoSpawn", this.tiempoSpawn);
            nbt.putDouble("tiempoNoche", this.tiempoNoche);
            nbt.putDouble("tiempoEntidades", this.tiempoEntidades);
            nbt.putDouble("tiempoEstructuras", this.tiempoEstructuras);
            nbt.putDouble("spawnNGlobal", this.spawnNGlobal);
            nbt.putDouble("tiempoRompeVidrios", this.tiempoRompeVidrios);
            return nbt;
        }

        public void syncData(LevelAccessor world) {
            this.setDirty();
            if (world instanceof ServerLevel level && !level.isClientSide()) {
                CompoundTag tag = this.save(new CompoundTag(), level.registryAccess());
                PacketDistributor.sendToAllPlayers(new SavedDataSyncPayload(0, tag));
            }
        }

        public static MapVariables get(LevelAccessor world) {
            if (world instanceof ServerLevelAccessor serverLevelAccessor) {
                ServerLevel overworld = serverLevelAccessor.getLevel().getServer().getLevel(Level.OVERWORLD);
                if (overworld == null) {
                    return clientSide;
                }
                return overworld.getDataStorage().computeIfAbsent(FACTORY, DATA_NAME);
            }
            return clientSide;
        }

        private static final SavedData.Factory<MapVariables> FACTORY = new SavedData.Factory<>(
                MapVariables::new,
                (tag, provider) -> MapVariables.load(tag)
        );
    }

    public static class WorldVariables extends SavedData {
        public static final String DATA_NAME = "ashes1ashes_worldvars";
        static WorldVariables clientSide = new WorldVariables();

        public static WorldVariables load(CompoundTag tag) {
            WorldVariables data = new WorldVariables();
            data.read(tag);
            return data;
        }

        public void read(CompoundTag nbt) {
        }

        @Override
        public CompoundTag save(CompoundTag nbt, HolderLookup.Provider provider) {
            return nbt;
        }

        public void syncData(LevelAccessor world) {
            this.setDirty();
            if (world instanceof ServerLevel level && !level.isClientSide()) {
                CompoundTag tag = this.save(new CompoundTag(), level.registryAccess());
                PacketDistributor.sendToPlayersInDimension(level, new SavedDataSyncPayload(1, tag));
            }
        }

        public static WorldVariables get(LevelAccessor world) {
            if (world instanceof ServerLevel level) {
                return level.getDataStorage().computeIfAbsent(FACTORY, DATA_NAME);
            }
            return clientSide;
        }

        private static final SavedData.Factory<WorldVariables> FACTORY = new SavedData.Factory<>(
                WorldVariables::new,
                (tag, provider) -> WorldVariables.load(tag)
        );
    }

    @EventBusSubscriber(modid = Ashes1ashesMod.MODID)
    public static class EventBusVariableHandlers {
        @SubscribeEvent
        public static void onPlayerLoggedInSyncPlayerVariables(PlayerEvent.PlayerLoggedInEvent event) {
            if (!event.getEntity().level().isClientSide()) {
                for (Entity entityIterator : new ArrayList<>(event.getEntity().level().players())) {
                    getPlayerVariables(entityIterator).syncPlayerVariables(entityIterator);
                }
            }
        }

        @SubscribeEvent
        public static void onPlayerRespawnedSyncPlayerVariables(PlayerEvent.PlayerRespawnEvent event) {
            if (!event.getEntity().level().isClientSide()) {
                for (Entity entityIterator : new ArrayList<>(event.getEntity().level().players())) {
                    getPlayerVariables(entityIterator).syncPlayerVariables(entityIterator);
                }
            }
        }

        @SubscribeEvent
        public static void onPlayerChangedDimensionSyncPlayerVariables(PlayerEvent.PlayerChangedDimensionEvent event) {
            if (!event.getEntity().level().isClientSide()) {
                for (Entity entityIterator : new ArrayList<>(event.getEntity().level().players())) {
                    getPlayerVariables(entityIterator).syncPlayerVariables(entityIterator);
                }
            }
        }

        @SubscribeEvent
        public static void clonePlayer(PlayerEvent.Clone event) {
            event.getOriginal().revive();
            PlayerVariables original = getPlayerVariables(event.getOriginal());
            PlayerVariables clone = getPlayerVariables(event.getEntity());
            clone.playerPosicionX = original.playerPosicionX;
            clone.playerPosicionY = original.playerPosicionY;
            clone.playerPosicionZ = original.playerPosicionZ;
            if (!event.isWasDeath()) {
                clone.PlayerEntra = original.PlayerEntra;
                clone.PlayerEntraBloque = original.PlayerEntraBloque;
            }
            if (!event.getEntity().level().isClientSide()) {
                for (Entity entityIterator : new ArrayList<>(event.getEntity().level().players())) {
                    getPlayerVariables(entityIterator).syncPlayerVariables(entityIterator);
                }
            }
        }

        @SubscribeEvent
        public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
            if (!event.getEntity().level().isClientSide()) {
                MapVariables mapData = MapVariables.get(event.getEntity().level());
                WorldVariables worldData = WorldVariables.get(event.getEntity().level());
                ServerPlayer player = (ServerPlayer) event.getEntity();
                if (mapData != null) {
                    CompoundTag tag = mapData.save(new CompoundTag(), player.registryAccess());
                    PacketDistributor.sendToPlayer(player, new SavedDataSyncPayload(0, tag));
                }
                if (worldData != null) {
                    CompoundTag tag = worldData.save(new CompoundTag(), player.registryAccess());
                    PacketDistributor.sendToPlayer(player, new SavedDataSyncPayload(1, tag));
                }
            }
        }

        @SubscribeEvent
        public static void onPlayerChangedDimension(PlayerEvent.PlayerChangedDimensionEvent event) {
            if (!event.getEntity().level().isClientSide()) {
                WorldVariables worldData = WorldVariables.get(event.getEntity().level());
                if (worldData != null) {
                    ServerPlayer player = (ServerPlayer) event.getEntity();
                    CompoundTag tag = worldData.save(new CompoundTag(), player.registryAccess());
                    PacketDistributor.sendToPlayer(player, new SavedDataSyncPayload(1, tag));
                }
            }
        }
    }
}
