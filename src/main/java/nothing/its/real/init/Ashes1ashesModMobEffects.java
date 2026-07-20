package nothing.its.real.init;

import net.neoforged.neoforge.registries.DeferredHolder;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.neoforged.neoforge.registries.DeferredRegister;

import nothing.its.real.potion.TPMobEffect;
public class Ashes1ashesModMobEffects {
    public static final DeferredRegister<MobEffect> REGISTRY = DeferredRegister.create(Registries.MOB_EFFECT, "ashes1ashes");
    public static final DeferredHolder<MobEffect, MobEffect> TP = REGISTRY.register("tp", () -> new TPMobEffect());
}

