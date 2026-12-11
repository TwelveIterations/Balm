package net.blay09.mods.balm.neoforge.client.gui.screens.inventory.internal;

import net.blay09.mods.balm.client.gui.screens.BalmScreenFactory;
import net.blay09.mods.balm.client.gui.screens.inventory.BalmMenuScreenRegistrar;
import net.blay09.mods.balm.neoforge.platform.event.internal.ModBusEventRegister;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.MenuAccess;
import net.minecraft.core.Holder;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;

import java.util.function.Supplier;

public class NeoForgeBalmMenuScreenRegistrar implements BalmMenuScreenRegistrar, ModBusEventRegister {

    private final DependentDeferredRegister.MenuScreen deferredRegister;

    public NeoForgeBalmMenuScreenRegistrar(String namespace) {
        deferredRegister = DependentDeferredRegister.createMenuScreens(namespace);
    }

    @Override
    public void register(IEventBus modBus) {
        deferredRegister.register(modBus);
    }

    @Override
    public <TMenu extends AbstractContainerMenu, TScreen extends Screen & MenuAccess<TMenu>> void register(Holder<MenuType<TMenu>> menuTypeHolder, BalmScreenFactory<TMenu, TScreen> screenFactory) {
        final MenuScreens.ScreenConstructor<TMenu, TScreen> constructor = screenFactory::create;
        deferredRegister.register(menuTypeHolder.key().identifier().getPath(), () -> constructor);
    }

    @Override
    public <TMenu extends AbstractContainerMenu, TScreen extends Screen & MenuAccess<TMenu>> void register(String name, Supplier<MenuType<? extends TMenu>> menuTypeSupplier, BalmScreenFactory<TMenu, TScreen> screenFactory) {
        final MenuScreens.ScreenConstructor<TMenu, TScreen> constructor = screenFactory::create;
        deferredRegister.register(name, () -> constructor);
    }
}
