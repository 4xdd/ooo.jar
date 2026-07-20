package nothing.its.real.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import nothing.its.real.Ashes1ashesMod;
import nothing.its.real.worldgen.structure.Ashes1ashesTemplateStructure;

public class Ashes1ashesStructureTypes {
    public static final DeferredRegister<StructureType<?>> REGISTRY =
            DeferredRegister.create(Registries.STRUCTURE_TYPE, Ashes1ashesMod.MODID);

    public static final DeferredHolder<StructureType<?>, StructureType<Ashes1ashesTemplateStructure>> TEMPLATE =
            REGISTRY.register("template", () -> () -> Ashes1ashesTemplateStructure.CODEC);
}
