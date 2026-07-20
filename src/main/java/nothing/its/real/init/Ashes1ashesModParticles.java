/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.particles.ParticleType
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.client.event.RegisterParticleProvidersEvent
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber$Bus
 */
package nothing.its.real.init;

import net.minecraft.core.particles.ParticleType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterParticleProvidersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import nothing.its.real.client.particle.PuntoBlancoParticle;
import nothing.its.real.client.particle.PuntoDosParticle;
import nothing.its.real.client.particle.PuntoNegroParticle;
import nothing.its.real.client.particle.PuntoParticle;
import nothing.its.real.init.Ashes1ashesModParticleTypes;

@Mod.EventBusSubscriber(bus=Mod.EventBusSubscriber.Bus.MOD, value={Dist.CLIENT})
public class Ashes1ashesModParticles {
    @SubscribeEvent
    public static void registerParticles(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet((ParticleType)Ashes1ashesModParticleTypes.PUNTO.get(), PuntoParticle::provider);
        event.registerSpriteSet((ParticleType)Ashes1ashesModParticleTypes.PUNTO_DOS.get(), PuntoDosParticle::provider);
        event.registerSpriteSet((ParticleType)Ashes1ashesModParticleTypes.PUNTO_NEGRO.get(), PuntoNegroParticle::provider);
        event.registerSpriteSet((ParticleType)Ashes1ashesModParticleTypes.PUNTO_BLANCO.get(), PuntoBlancoParticle::provider);
    }
}

