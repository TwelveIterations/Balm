package net.blay09.mods.balm.forge.client.gui.screens.inventory.internal;

import net.blay09.mods.balm.client.gui.screens.BalmScreenFactory;
import net.blay09.mods.balm.client.gui.screens.inventory.BalmMenuScreenRegistrar;
import net.blay09.mods.balm.forge.platform.event.internal.ModBusEventRegister;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.MenuAccess;
import net.minecraft.core.Holder;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ForgeBalmMenuScreenRegistrar implements BalmMenuScreenRegistrar, ModBusEventRegister {

    private final DeferredRegister<MenuScreens.ScreenConstructor<?, ?>> deferredRegister;

    public ForgeBalmMenuScreenRegistrar(String namespace) {
        deferredRegister = DeferredRegister.create(ClientRegistries.MENU_SCREEN, namespace);
    }

    @Override
    public void register(BusGroup busGroup) {
        deferredRegister.register(busGroup);
    }

    @Override
    public <TMenu extends AbstractContainerMenu, TScreen extends Screen & MenuAccess<TMenu>> void register(Holder<MenuType<TMenu>> menuTypeHolder, BalmScreenFactory<TMenu, TScreen> screenFactory) {
        deferredRegister.<MenuScreens.ScreenConstructor<TMenu, TScreen>>register(menuTypeHolder.unwrapKey().orElseThrow().identifier().getPath(), () -> screenFactory::create);
    }

    @Override
    public <TMenu extends AbstractContainerMenu, TScreen extends Screen & MenuAccess<TMenu>> void register(String name, Supplier<MenuType<? extends TMenu>> menuTypeSupplier, BalmScreenFactory<TMenu, TScreen> screenFactory) {
        deferredRegister.<MenuScreens.ScreenConstructor<TMenu, TScreen>>register(name, () -> screenFactory::create);
    }
}
