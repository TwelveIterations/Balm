package net.blay09.mods.balm.neoforge.client.particle.internal;

import net.blay09.mods.balm.client.particle.BalmParticleProviderRegistrar;
import net.blay09.mods.balm.neoforge.platform.event.internal.ModBusEventRegister;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleResources;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;

import java.util.function.Function;

public class NeoForgeBalmParticleProviderRegistrar implements BalmParticleProviderRegistrar, ModBusEventRegister {
    private final DependentDeferredRegister.ParticleProviders deferredRegister;

    public NeoForgeBalmParticleProviderRegistrar(String namespace) {
        deferredRegister = DependentDeferredRegister.createParticleProviders(namespace);
    }

    @Override
    public void register(IEventBus modBus) {
        deferredRegister.register(modBus);
    }

    @Override
    public <T extends ParticleOptions> void register(Holder<? extends ParticleType<T>> particleType, Function<SpriteSet, ParticleProvider<T>> factory) {
        deferredRegister.register(particleType.key().identifier().getPath(),
                () -> ParticleResources.instantiateSpriteParticleRegistration(particleType.value(), factory::apply));
    }

    @Override
    public <T extends ParticleOptions> void register(Holder<? extends ParticleType<T>> particleType, ParticleProvider<T> provider) {
        deferredRegister.register(particleType.key().identifier().getPath(),
                () -> ParticleResources.instantiateSpriteParticleRegistration(particleType.value(), spriteSet -> provider));
    }
}
