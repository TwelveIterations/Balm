package net.blay09.mods.balm.forge.client.internal;

import com.mojang.serialization.MapCodec;
import net.blay09.mods.balm.client.BalmRangeSelectItemModelPropertyRegistrar;
import net.blay09.mods.balm.forge.platform.event.internal.ModBusEventRegister;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperty;
import net.minecraft.resources.Identifier;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.registries.DeferredRegister;

public class ForgeBalmRangeSelectItemModelPropertyRegistrar implements BalmRangeSelectItemModelPropertyRegistrar, ModBusEventRegister {

    private final DeferredRegister<MapCodec<? extends RangeSelectItemModelProperty>> deferredRegister;

    public ForgeBalmRangeSelectItemModelPropertyRegistrar(String namespace) {
        deferredRegister = DeferredRegister.create(ClientRegistries.RANGE_SELECT_ITEM_MODEL_PROPERTY_TYPE, namespace);
    }

    @Override
    public void register(BusGroup busGroup) {
        deferredRegister.register(busGroup);
    }

    @Override
    public void register(Identifier id, MapCodec<? extends RangeSelectItemModelProperty> mapCodec) {
        deferredRegister.register(id.getPath(), () -> mapCodec);
    }
}
