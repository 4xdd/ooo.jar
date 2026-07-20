package nothing.its.real.worldgen.structure;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.TemplateStructurePiece;
import net.minecraft.world.level.levelgen.structure.templatesystem.BlockIgnoreProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.LiquidSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;
import nothing.its.real.init.Ashes1ashesStructurePieceTypes;

public class Ashes1ashesTemplateStructurePiece extends TemplateStructurePiece {
    public Ashes1ashesTemplateStructurePiece(StructureTemplateManager manager, ResourceLocation template, BlockPos pos) {
        super(
                Ashes1ashesStructurePieceTypes.TEMPLATE.get(),
                0,
                manager,
                template,
                template.toString(),
                defaultSettings(),
                pos
        );
    }

    public Ashes1ashesTemplateStructurePiece(StructureTemplateManager manager, CompoundTag tag) {
        super(Ashes1ashesStructurePieceTypes.TEMPLATE.get(), tag, manager, ignored -> defaultSettings());
    }

    private static StructurePlaceSettings defaultSettings() {
        return new StructurePlaceSettings()
                .setRotation(Rotation.NONE)
                .setMirror(Mirror.NONE)
                .addProcessor(BlockIgnoreProcessor.STRUCTURE_BLOCK)
                .setLiquidSettings(LiquidSettings.APPLY_WATERLOGGING);
    }

    @Override
    protected void handleDataMarker(String name, BlockPos pos, ServerLevelAccessor level, RandomSource random, BoundingBox box) {
    }
}
