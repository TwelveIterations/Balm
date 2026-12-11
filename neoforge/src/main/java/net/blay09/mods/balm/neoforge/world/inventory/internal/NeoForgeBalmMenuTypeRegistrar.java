package net.blay09.mods.balm.neoforge.world.inventory.internal;

import net.blay09.mods.balm.world.BalmMenuFactory;
import net.blay09.mods.balm.world.inventory.internal.AbstractBalmMenuTypeRegistrarImpl;
import net.blay09.mods.balm.core.BalmRegistrar;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.neoforge.network.ExtendedMenuSupplier;

public class NeoForgeBalmMenuTypeRegistrar extends AbstractBalmMenuTypeRegistrarImpl {
    public NeoForgeBalmMenuTypeRegistrar(BalmRegistrar registrar, String namespace) {
        super(registrar, namespace);
    }

    @Override
    public <TMenu extends AbstractContainerMenu, TPayload> MenuType<TMenu> createMenuType(BalmMenuFactory<TMenu, TPayload> factory) {
        return new MenuType<>((ExtendedMenuSupplier<TMenu>) (syncId, inventory, buf) -> factory.create(syncId,
                inventory,
                factory.getStreamCodec().decode(buf)),
                FeatureFlagSet.of(FeatureFlags.VANILLA));
    }
}
