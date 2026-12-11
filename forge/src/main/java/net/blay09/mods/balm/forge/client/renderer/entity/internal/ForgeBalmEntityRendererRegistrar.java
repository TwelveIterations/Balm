package net.blay09.mods.balm.forge.client.renderer.entity.internal;

import net.blay09.mods.balm.client.renderer.entity.BalmEntityRendererRegistrar;
import net.blay09.mods.balm.forge.platform.event.internal.ModBusEventRegister;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ForgeBalmEntityRendererRegistrar implements BalmEntityRendererRegistrar, ModBusEventRegister {
    private final DeferredRegister<EntityRendererProvider<?>> deferredRegister;

    public ForgeBalmEntityRendererRegistrar(String namespace) {
        deferredRegister = DeferredRegister.create(ClientRegistries.ENTITY_RENDERER, namespace);
    }

    @Override
    public void register(BusGroup busGroup) {
        deferredRegister.register(busGroup);
    }

    @Override
    public <T extends Entity> void register(Holder<? extends EntityType<? extends T>> entityTypeHolder, EntityRendererProvider<? super T> provider) {
        deferredRegister.register(entityTypeHolder.unwrapKey().orElseThrow().identifier().getPath(), () -> provider);
    }

    @Override
    public <T extends Entity> void register(String name, Supplier<? extends EntityType<? extends T>> entityTypeSupplier, EntityRendererProvider<? super T> provider) {
        deferredRegister.register(name, () -> provider);
    }
}
