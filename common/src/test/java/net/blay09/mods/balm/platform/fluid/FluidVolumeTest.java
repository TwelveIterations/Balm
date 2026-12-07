package net.blay09.mods.balm.platform.fluid;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FluidVolumeTest {
    @Test
    void addsAndSubtractsAcrossUnitsPreservingReceiverUnit() {
        assertEquals(FluidVolume.millibuckets(1500), FluidVolume.millibuckets(500).plus(FluidVolume.buckets(1)));
        assertEquals(FluidVolume.millibuckets(-500), FluidVolume.millibuckets(500).minus(FluidVolume.buckets(1)));
        assertEquals(FluidVolume.buckets(1), FluidVolume.buckets(1).plus(FluidVolume.millibuckets(500)));
        assertEquals(FluidVolume.buckets(1), FluidVolume.buckets(1).minus(FluidVolume.millibuckets(500)));
    }

    @Test
    void arithmeticRejectsOverflow() {
        assertThrows(ArithmeticException.class, () -> FluidVolume.buckets(Long.MAX_VALUE).plus(FluidVolume.BUCKET));
        assertThrows(ArithmeticException.class, () -> FluidVolume.buckets(Long.MIN_VALUE).minus(FluidVolume.BUCKET));
    }

    @Test
    void countsWholeUnitsAcrossUnitsWithoutIntermediateRounding() {
        assertEquals(4, FluidVolume.millibuckets(2500).wholeUnitsOf(FluidVolume.millibuckets(600)));
        assertEquals(2, FluidVolume.buckets(5).wholeUnitsOf(FluidVolume.buckets(2)));
        assertEquals(3, FluidVolume.millibuckets(1).wholeUnitsOf(FluidVolume.droplets(25)));
        assertEquals(0, FluidVolume.droplets(80).wholeUnitsOf(FluidVolume.millibuckets(1)));
        assertEquals(0, FluidVolume.buckets(0).wholeUnitsOf(FluidVolume.millibuckets(1)));
        assertEquals(-2, FluidVolume.buckets(-5).wholeUnitsOf(FluidVolume.buckets(2)));
    }

    @Test
    void countsWholeUnitsWithoutIntermediateOverflow() {
        assertEquals(81, FluidVolume.millibuckets(Long.MAX_VALUE).wholeUnitsOf(FluidVolume.droplets(Long.MAX_VALUE)));
        assertThrows(ArithmeticException.class, () -> FluidVolume.buckets(Long.MAX_VALUE).wholeUnitsOf(FluidVolume.droplets(1)));
        assertThrows(ArithmeticException.class, () -> FluidVolume.buckets(1).wholeUnitsOf(FluidVolume.buckets(0)));
    }

    @Test
    void onlyZeroIsEmpty() {
        assertTrue(FluidVolume.buckets(0).isEmpty());
        assertFalse(FluidVolume.droplets(1).isEmpty());
        assertFalse(FluidVolume.millibuckets(-1).isEmpty());
    }

    @Test
    void comparesEquivalentAmountsAcrossUnits() {
        final var bucket = FluidVolume.buckets(1);
        final var millibuckets = FluidVolume.millibuckets(1000);

        assertFalse(bucket.isLessThan(millibuckets));
        assertFalse(bucket.isGreaterThan(millibuckets));
        assertTrue(bucket.isAtLeast(millibuckets));
        assertTrue(bucket.isAtMost(millibuckets));
    }

    @Test
    void preservesFractionalDifferencesAcrossUnits() {
        final var smaller = FluidVolume.droplets(80);
        final var larger = FluidVolume.millibuckets(1);

        assertTrue(smaller.isLessThan(larger));
        assertTrue(larger.isGreaterThan(smaller));
        assertFalse(smaller.isAtLeast(larger));
        assertFalse(larger.isAtMost(smaller));
    }

    @Test
    void comparesWithoutOverflow() {
        assertTrue(FluidVolume.buckets(Long.MAX_VALUE).isGreaterThan(FluidVolume.droplets(Long.MAX_VALUE)));
        assertTrue(FluidVolume.buckets(Long.MIN_VALUE).isLessThan(FluidVolume.droplets(Long.MIN_VALUE)));
    }
}
