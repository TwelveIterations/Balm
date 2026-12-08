package net.blay09.mods.balm.neoforge.client.internal;

import com.mojang.serialization.MapCodec;
import net.blay09.mods.balm.client.BalmRangeSelectItemModelPropertyRegistrar;
import net.blay09.mods.balm.neoforge.platform.event.internal.ModBusEventRegister;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperty;
import net.minecraft.resources.Identifier;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class NeoForgeBalmRangeSelectItemModelPropertyRegistrar implements BalmRangeSelectItemModelPropertyRegistrar, ModBusEventRegister {

    private final DeferredRegister<MapCodec<? extends RangeSelectItemModelProperty>> deferredRegister;

    public NeoForgeBalmRangeSelectItemModelPropertyRegistrar(String namespace) {
        deferredRegister = DeferredRegister.create(ClientRegistries.RANGE_SELECT_ITEM_MODEL_PROPERTY_TYPE, namespace);
    }

    @Override
    public void register(IEventBus modBus) {
        deferredRegister.register(modBus);
    }

    @Override
    public void register(Identifier id, MapCodec<? extends RangeSelectItemModelProperty> mapCodec) {
        deferredRegister.register(id.getPath(), () -> mapCodec);
    }
}
