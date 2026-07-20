package nothing.its.real.init;

import net.neoforged.neoforge.registries.DeferredHolder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.decoration.PaintingVariant;
import net.neoforged.neoforge.registries.DeferredRegister;

public class Ashes1ashesModPaintings {
    public static final DeferredRegister<PaintingVariant> REGISTRY = DeferredRegister.create(Registries.PAINTING_VARIANT, "ashes1ashes");
    public static final DeferredHolder<PaintingVariant, PaintingVariant> TOMINO = REGISTRY.register("tomino", () -> new PaintingVariant(32, 42, ResourceLocation.fromNamespaceAndPath("ashes1ashes", "tomino")));
}

