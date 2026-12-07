package net.blay09.mods.balm.platform.fluid;

import net.minecraft.world.level.material.Fluid;

public interface FluidTank {
    default FluidVolume fill(int slot, Fluid fluid, FluidVolume maxFill, boolean simulate) {
        return new FluidVolume(fill(slot, fluid, maxFill.toPlatform(), simulate), FluidVolume.Unit.platform());
    }

    default FluidVolume drain(int slot, Fluid fluid, FluidVolume maxDrain, boolean simulate) {
        return new FluidVolume(drain(slot, fluid, maxDrain.toPlatform(), simulate), FluidVolume.Unit.platform());
    }

    default void setFluid(int slot, Fluid fluid, FluidVolume amount) {
        setFluid(slot, fluid, amount.toPlatform());
    }

    default FluidVolume getAmountAs(int slot, FluidVolume.Unit unit) {
        return new FluidVolume(getAmount(slot), FluidVolume.Unit.platform()).to(unit);
    }

    default FluidVolume getAmountAsVolume(int slot) {
        return new FluidVolume(getAmount(slot), FluidVolume.Unit.platform());
    }

    default void setAmount(int slot, FluidVolume amount) {
        setAmount(slot, amount.toPlatform());
    }

    default FluidVolume getCapacityAs(int slot, FluidVolume.Unit unit) {
        return new FluidVolume(getCapacity(slot), FluidVolume.Unit.platform()).to(unit);
    }

    default FluidVolume getCapacityAsVolume(int slot) {
        return new FluidVolume(getCapacity(slot), FluidVolume.Unit.platform());
    }

    long fill(int slot, Fluid fluid, long maxFill, boolean simulate);

    long drain(int slot, Fluid fluid, long maxDrain, boolean simulate);

    Fluid getFluid(int slot);

    void setFluid(int slot, Fluid fluid, long amount);

    long getAmount(int slot);

    void setAmount(int slot, long amount);

    long getCapacity(int slot);

    boolean canDrain(int slot, Fluid fluid);

    boolean canFill(int slot, Fluid fluid);

    boolean isEmpty(int slot);

    int getSlotCount();
}
