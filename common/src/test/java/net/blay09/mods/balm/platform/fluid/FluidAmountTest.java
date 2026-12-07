package net.blay09.mods.balm.platform.fluid;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FluidAmountTest {
    @Test
    void countsWholeUnitsAcrossUnitsWithoutIntermediateRounding() {
        assertEquals(4, FluidAmount.millibuckets(2500).wholeUnitsOf(FluidAmount.millibuckets(600)));
        assertEquals(2, FluidAmount.buckets(5).wholeUnitsOf(FluidAmount.buckets(2)));
        assertEquals(3, FluidAmount.millibuckets(1).wholeUnitsOf(FluidAmount.droplets(25)));
        assertEquals(0, FluidAmount.droplets(80).wholeUnitsOf(FluidAmount.millibuckets(1)));
        assertEquals(0, FluidAmount.buckets(0).wholeUnitsOf(FluidAmount.millibuckets(1)));
        assertEquals(-2, FluidAmount.buckets(-5).wholeUnitsOf(FluidAmount.buckets(2)));
    }

    @Test
    void countsWholeUnitsWithoutIntermediateOverflow() {
        assertEquals(81, FluidAmount.millibuckets(Long.MAX_VALUE).wholeUnitsOf(FluidAmount.droplets(Long.MAX_VALUE)));
        assertThrows(ArithmeticException.class, () -> FluidAmount.buckets(Long.MAX_VALUE).wholeUnitsOf(FluidAmount.droplets(1)));
        assertThrows(ArithmeticException.class, () -> FluidAmount.buckets(1).wholeUnitsOf(FluidAmount.buckets(0)));
    }

    @Test
    void onlyZeroIsEmpty() {
        assertTrue(FluidAmount.buckets(0).isEmpty());
        assertFalse(FluidAmount.droplets(1).isEmpty());
        assertFalse(FluidAmount.millibuckets(-1).isEmpty());
    }

    @Test
    void comparesEquivalentAmountsAcrossUnits() {
        final var bucket = FluidAmount.buckets(1);
        final var millibuckets = FluidAmount.millibuckets(1000);

        assertFalse(bucket.isLessThan(millibuckets));
        assertFalse(bucket.isGreaterThan(millibuckets));
        assertTrue(bucket.isAtLeast(millibuckets));
        assertTrue(bucket.isAtMost(millibuckets));
    }

    @Test
    void preservesFractionalDifferencesAcrossUnits() {
        final var smaller = FluidAmount.droplets(80);
        final var larger = FluidAmount.millibuckets(1);

        assertTrue(smaller.isLessThan(larger));
        assertTrue(larger.isGreaterThan(smaller));
        assertFalse(smaller.isAtLeast(larger));
        assertFalse(larger.isAtMost(smaller));
    }

    @Test
    void comparesWithoutOverflow() {
        assertTrue(FluidAmount.buckets(Long.MAX_VALUE).isGreaterThan(FluidAmount.droplets(Long.MAX_VALUE)));
        assertTrue(FluidAmount.buckets(Long.MIN_VALUE).isLessThan(FluidAmount.droplets(Long.MIN_VALUE)));
    }
}
