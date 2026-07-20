package nothing.its.real;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import nothing.its.real.configuration.ConfiguracionConfiguration;
import nothing.its.real.init.Ashes1ashesModBlocks;
import nothing.its.real.init.Ashes1ashesModEntities;
import nothing.its.real.init.Ashes1ashesModItems;
import nothing.its.real.init.Ashes1ashesModMobEffects;
import nothing.its.real.init.Ashes1ashesModPaintings;
import nothing.its.real.init.Ashes1ashesModParticleTypes;
import nothing.its.real.init.Ashes1ashesModSounds;
import nothing.its.real.init.Ashes1ashesModTabs;
import nothing.its.real.init.Ashes1ashesStructurePieceTypes;
import nothing.its.real.init.Ashes1ashesStructureTypes;
import nothing.its.real.network.Ashes1ashesModVariables;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.ConcurrentLinkedQueue;

@Mod(Ashes1ashesMod.MODID)
public class Ashes1ashesMod {
    public static final String MODID = "ashes1ashes";
    public static final Logger LOGGER = LogManager.getLogger(Ashes1ashesMod.class);

    private static final Collection<AbstractMap.SimpleEntry<Runnable, Integer>> workQueue = new ConcurrentLinkedQueue<>();

    public Ashes1ashesMod(IEventBus modEventBus, ModContainer modContainer) {
        NeoForge.EVENT_BUS.register(this);

        Ashes1ashesModSounds.REGISTRY.register(modEventBus);
        Ashes1ashesModBlocks.REGISTRY.register(modEventBus);
        Ashes1ashesModItems.REGISTRY.register(modEventBus);
        Ashes1ashesModEntities.REGISTRY.register(modEventBus);
        Ashes1ashesModTabs.REGISTRY.register(modEventBus);
        Ashes1ashesModMobEffects.REGISTRY.register(modEventBus);
        Ashes1ashesModPaintings.REGISTRY.register(modEventBus);
        Ashes1ashesModParticleTypes.REGISTRY.register(modEventBus);
        Ashes1ashesModVariables.ATTACHMENTS.register(modEventBus);
        Ashes1ashesStructureTypes.REGISTRY.register(modEventBus);
        Ashes1ashesStructurePieceTypes.REGISTRY.register(modEventBus);

        modEventBus.addListener(Ashes1ashesModVariables::registerPayloads);

        modContainer.registerConfig(ModConfig.Type.COMMON, ConfiguracionConfiguration.SPEC, "000.jar Configuration.toml");
    }

    public static void queueServerWork(int tick, Runnable action) {
        workQueue.add(new AbstractMap.SimpleEntry<>(action, tick));
    }

    @SubscribeEvent
    public void tick(ServerTickEvent.Post event) {
        ArrayList<AbstractMap.SimpleEntry<Runnable, Integer>> actions = new ArrayList<>();
        workQueue.forEach(work -> {
            work.setValue(work.getValue() - 1);
            if (work.getValue() == 0) {
                actions.add(work);
            }
        });
        actions.forEach(e -> e.getKey().run());
        workQueue.removeAll(actions);
    }
}
