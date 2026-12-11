package net.blay09.mods.balm.neoforge.client.renderer.entity.internal;

import net.blay09.mods.balm.client.renderer.entity.BalmEntityRendererRegistrar;
import net.blay09.mods.balm.neoforge.platform.event.internal.ModBusEventRegister;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;

import java.util.function.Supplier;

public class NeoForgeBalmEntityRendererRegistrar implements BalmEntityRendererRegistrar, ModBusEventRegister {
    private final DependentDeferredRegister.EntityRenderers deferredRegister;

    public NeoForgeBalmEntityRendererRegistrar(String namespace) {
        deferredRegister = DependentDeferredRegister.createEntityRenderers(namespace);
    }

    @Override
    public void register(IEventBus modBus) {
        deferredRegister.register(modBus);
    }

    @Override
    public <T extends Entity> void register(Holder<? extends EntityType<? extends T>> entityTypeHolder, EntityRendererProvider<? super T> provider) {
        deferredRegister.register(entityTypeHolder.key().identifier().getPath(), () -> provider);
    }

    @Override
    public <T extends Entity> void register(String name, Supplier<? extends EntityType<? extends T>> entityTypeSupplier, EntityRendererProvider<? super T> provider) {
        deferredRegister.register(name, () -> provider);
    }
}
