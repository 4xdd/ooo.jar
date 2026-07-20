/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.particles.ParticleType
 *  net.minecraft.core.particles.SimpleParticleType
 *  net.minecraftforge.registries.DeferredRegister
 *  net.minecraftforge.registries.ForgeRegistries
 *  net.minecraftforge.registries.IForgeRegistry
 *  net.minecraftforge.registries.RegistryObject
 */
package nothing.its.real.init;

import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.RegistryObject;

public class Ashes1ashesModParticleTypes {
    public static final DeferredRegister<ParticleType<?>> REGISTRY = DeferredRegister.create((IForgeRegistry)ForgeRegistries.PARTICLE_TYPES, (String)"ashes1ashes");
    public static final RegistryObject<SimpleParticleType> PUNTO = REGISTRY.register("punto", () -> new SimpleParticleType(false));
    public static final RegistryObject<SimpleParticleType> PUNTO_DOS = REGISTRY.register("punto_dos", () -> new SimpleParticleType(false));
    public static final RegistryObject<SimpleParticleType> PUNTO_NEGRO = REGISTRY.register("punto_negro", () -> new SimpleParticleType(false));
    public static final RegistryObject<SimpleParticleType> PUNTO_BLANCO = REGISTRY.register("punto_blanco", () -> new SimpleParticleType(false));
}

