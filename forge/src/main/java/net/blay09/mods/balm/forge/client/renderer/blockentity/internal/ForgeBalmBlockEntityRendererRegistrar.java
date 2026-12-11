package net.blay09.mods.balm.forge.client.renderer.blockentity.internal;

import net.blay09.mods.balm.client.renderer.blockentity.BalmBlockEntityRendererRegistrar;
import net.blay09.mods.balm.forge.platform.event.internal.ModBusEventRegister;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ForgeBalmBlockEntityRendererRegistrar implements BalmBlockEntityRendererRegistrar, ModBusEventRegister {
    private final DeferredRegister<BlockEntityRendererProvider<?, ?>> deferredRegister;

    public ForgeBalmBlockEntityRendererRegistrar(String namespace) {
        deferredRegister = DeferredRegister.create(ClientRegistries.BLOCK_ENTITY_RENDERER, namespace);
    }

    @Override
    public void register(BusGroup busGroup) {
        deferredRegister.register(busGroup);
    }

    @Override
    public <TBlockEntity extends BlockEntity, TBlockEntityRenderState extends BlockEntityRenderState> void register(Holder<BlockEntityType<TBlockEntity>> blockEntityTypeHolder, BlockEntityRendererProvider<? super TBlockEntity, ? super TBlockEntityRenderState> provider) {
        deferredRegister.register(blockEntityTypeHolder.unwrapKey().orElseThrow().identifier().getPath(), () -> provider);
    }

    @Override
    public <TBlockEntity extends BlockEntity, TBlockEntityRenderState extends BlockEntityRenderState> void register(String name, Supplier<BlockEntityType<TBlockEntity>> blockEntityTypeSupplier, BlockEntityRendererProvider<? super TBlockEntity, ? super TBlockEntityRenderState> provider) {
        deferredRegister.register(name, () -> provider);
    }
}
