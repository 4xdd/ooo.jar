package nothing.its.real.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import nothing.its.real.Ashes1ashesMod;
import nothing.its.real.worldgen.structure.Ashes1ashesTemplateStructurePiece;

public class Ashes1ashesStructurePieceTypes {
    public static final DeferredRegister<StructurePieceType> REGISTRY =
            DeferredRegister.create(Registries.STRUCTURE_PIECE, Ashes1ashesMod.MODID);

    public static final DeferredHolder<StructurePieceType, StructurePieceType> TEMPLATE =
            REGISTRY.register("template", () -> (StructurePieceType.StructureTemplateType) Ashes1ashesTemplateStructurePiece::new);
}
