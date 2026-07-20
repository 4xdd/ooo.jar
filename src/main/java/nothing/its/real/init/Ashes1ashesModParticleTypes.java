package nothing.its.real.init;

import net.neoforged.neoforge.registries.DeferredHolder;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.neoforged.neoforge.registries.DeferredRegister;

public class Ashes1ashesModParticleTypes {
    public static final DeferredRegister<ParticleType<?>> REGISTRY = DeferredRegister.create(Registries.PARTICLE_TYPE, "ashes1ashes");
    public static final DeferredHolder<ParticleType<?>, SimpleParticleType> PUNTO = REGISTRY.register("punto", () -> new SimpleParticleType(false));
    public static final DeferredHolder<ParticleType<?>, SimpleParticleType> PUNTO_DOS = REGISTRY.register("punto_dos", () -> new SimpleParticleType(false));
    public static final DeferredHolder<ParticleType<?>, SimpleParticleType> PUNTO_NEGRO = REGISTRY.register("punto_negro", () -> new SimpleParticleType(false));
    public static final DeferredHolder<ParticleType<?>, SimpleParticleType> PUNTO_BLANCO = REGISTRY.register("punto_blanco", () -> new SimpleParticleType(false));
}

