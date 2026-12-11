package net.blay09.mods.balm.neoforge.client.renderer.blockentity.internal;

import net.blay09.mods.balm.client.renderer.blockentity.BalmBlockEntityRendererRegistrar;
import net.blay09.mods.balm.neoforge.platform.event.internal.ModBusEventRegister;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;

import java.util.function.Supplier;

public class NeoForgeBalmBlockEntityRendererRegistrar implements BalmBlockEntityRendererRegistrar, ModBusEventRegister {
    private final DependentDeferredRegister.BlockEntityRenderers deferredRegister;

    public NeoForgeBalmBlockEntityRendererRegistrar(String namespace) {
        deferredRegister = DependentDeferredRegister.createBlockEntityRenderers(namespace);
    }

    @Override
    public void register(IEventBus modBus) {
        deferredRegister.register(modBus);
    }

    @Override
    public <TBlockEntity extends BlockEntity, TBlockEntityRenderState extends BlockEntityRenderState> void register(Holder<BlockEntityType<TBlockEntity>> blockEntityTypeHolder, BlockEntityRendererProvider<? super TBlockEntity, ? super TBlockEntityRenderState> provider) {
        deferredRegister.register(blockEntityTypeHolder.key().identifier().getPath(), () -> provider);
    }

    @Override
    public <TBlockEntity extends BlockEntity, TBlockEntityRenderState extends BlockEntityRenderState> void register(String name, Supplier<BlockEntityType<TBlockEntity>> blockEntityTypeSupplier, BlockEntityRendererProvider<? super TBlockEntity, ? super TBlockEntityRenderState> provider) {
        deferredRegister.register(name, () -> provider);
    }
}
