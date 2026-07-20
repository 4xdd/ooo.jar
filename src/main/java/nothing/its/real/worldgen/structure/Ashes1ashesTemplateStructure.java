package nothing.its.real.worldgen.structure;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.WorldGenerationContext;
import net.minecraft.world.level.levelgen.heightproviders.HeightProvider;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePiecesBuilder;
import nothing.its.real.init.Ashes1ashesStructureTypes;

import java.util.Optional;

public class Ashes1ashesTemplateStructure extends Structure {
    public static final MapCodec<Ashes1ashesTemplateStructure> CODEC = RecordCodecBuilder.mapCodec(
            instance -> instance.group(
                    settingsCodec(instance),
                    ResourceLocation.CODEC.fieldOf("template").forGetter(structure -> structure.template),
                    HeightProvider.CODEC.fieldOf("start_height").forGetter(structure -> structure.startHeight),
                    Heightmap.Types.CODEC.optionalFieldOf("project_start_to_heightmap").forGetter(structure -> structure.projectStartToHeightmap)
            ).apply(instance, Ashes1ashesTemplateStructure::new)
    );

    private final ResourceLocation template;
    private final HeightProvider startHeight;
    private final Optional<Heightmap.Types> projectStartToHeightmap;

    public Ashes1ashesTemplateStructure(
            StructureSettings settings,
            ResourceLocation template,
            HeightProvider startHeight,
            Optional<Heightmap.Types> projectStartToHeightmap
    ) {
        super(settings);
        this.template = template;
        this.startHeight = startHeight;
        this.projectStartToHeightmap = projectStartToHeightmap;
    }

    @Override
    public Optional<GenerationStub> findGenerationPoint(GenerationContext context) {
        ChunkPos chunkPos = context.chunkPos();
        int y = this.startHeight.sample(context.random(), new WorldGenerationContext(context.chunkGenerator(), context.heightAccessor()));
        BlockPos origin = new BlockPos(chunkPos.getMinBlockX(), y, chunkPos.getMinBlockZ());

        if (this.projectStartToHeightmap.isPresent()) {
            int surfaceY = context.chunkGenerator().getFirstFreeHeight(
                    origin.getX(),
                    origin.getZ(),
                    this.projectStartToHeightmap.get(),
                    context.heightAccessor(),
                    context.randomState()
            );
            origin = new BlockPos(origin.getX(), y + surfaceY, origin.getZ());
        }

        BlockPos placeAt = origin;
        return Optional.of(new GenerationStub(placeAt, (StructurePiecesBuilder builder) -> builder.addPiece(
                new Ashes1ashesTemplateStructurePiece(context.structureTemplateManager(), this.template, placeAt)
        )));
    }

    @Override
    public StructureType<?> type() {
        return Ashes1ashesStructureTypes.TEMPLATE.get();
    }
}
