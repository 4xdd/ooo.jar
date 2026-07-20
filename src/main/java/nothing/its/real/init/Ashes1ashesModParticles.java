package nothing.its.real.init;

import nothing.its.real.Ashes1ashesMod;

import net.minecraft.core.particles.ParticleType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import nothing.its.real.client.particle.PuntoBlancoParticle;
import nothing.its.real.client.particle.PuntoDosParticle;
import nothing.its.real.client.particle.PuntoNegroParticle;
import nothing.its.real.client.particle.PuntoParticle;
import nothing.its.real.init.Ashes1ashesModParticleTypes;

@EventBusSubscriber(modid = Ashes1ashesMod.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class Ashes1ashesModParticles {
    @SubscribeEvent
    public static void registerParticles(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet((ParticleType)Ashes1ashesModParticleTypes.PUNTO.get(), PuntoParticle::provider);
        event.registerSpriteSet((ParticleType)Ashes1ashesModParticleTypes.PUNTO_DOS.get(), PuntoDosParticle::provider);
        event.registerSpriteSet((ParticleType)Ashes1ashesModParticleTypes.PUNTO_NEGRO.get(), PuntoNegroParticle::provider);
        event.registerSpriteSet((ParticleType)Ashes1ashesModParticleTypes.PUNTO_BLANCO.get(), PuntoBlancoParticle::provider);
    }
}

