package net.blay09.mods.balm.neoforge.client.particle.internal;

import net.blay09.mods.balm.client.particle.BalmParticleProviderRegistrar;
import net.blay09.mods.balm.neoforge.platform.event.internal.ModBusEventRegister;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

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
    @SuppressWarnings("unchecked")
    public <T extends ParticleOptions> void register(Holder<? extends ParticleType<T>> particleType, Function<SpriteSet, ParticleProvider<T>> factory) {
        if (!(particleType instanceof DeferredHolder<?, ?> deferredHolder)) {
            throw new UnsupportedOperationException("Particle provider registration on NeoForge requires a DeferredHolder.");
        }
        deferredRegister.registerSpriteRegistration((DeferredHolder<ParticleType<?>, ? extends ParticleType<T>>) deferredHolder, factory::apply);
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T extends ParticleOptions> void register(Holder<? extends ParticleType<T>> particleType, ParticleProvider<T> provider) {
        if (!(particleType instanceof DeferredHolder<?, ?> deferredHolder)) {
            throw new UnsupportedOperationException("Particle provider registration on NeoForge requires a DeferredHolder.");
        }
        deferredRegister.registerProvider((DeferredHolder<ParticleType<?>, ? extends ParticleType<T>>) deferredHolder, () -> provider);
    }
}
