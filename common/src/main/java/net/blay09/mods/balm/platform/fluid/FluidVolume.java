package net.blay09.mods.balm.platform.fluid;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.blay09.mods.balm.Balm;
import net.minecraft.util.StringRepresentable;

import java.math.BigInteger;
import java.util.Locale;

public record FluidVolume(long amount, Unit unit) {
    public static final MapCodec<FluidVolume> MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            Codec.LONG.fieldOf("value").forGetter(FluidVolume::amount),
            Unit.CODEC.fieldOf("unit").forGetter(FluidVolume::unit)
    ).apply(instance, FluidVolume::new));
    public static final Codec<FluidVolume> CODEC = MAP_CODEC.codec();

    public static final FluidVolume BUCKET = buckets(1);
    public static final FluidVolume BOTTLE = bottles(1);
    public static final FluidVolume MILLIBUCKET = millibuckets(1);
    public static final FluidVolume DROPLET = droplets(1);

    public static FluidVolume buckets(long amount) {
        return new FluidVolume(amount, Unit.BUCKETS);
    }

    public static FluidVolume bottles(long amount) {
        return new FluidVolume(amount, Unit.BOTTLES);
    }

    public static FluidVolume millibuckets(long amount) {
        return new FluidVolume(amount, Unit.MILLIBUCKETS);
    }

    public static FluidVolume droplets(long amount) {
        return new FluidVolume(amount, Unit.DROPLETS);
    }

    public FluidVolume to(Unit target) {
        return new FluidVolume(unit.convert(amount, target), target);
    }

    public long toPlatform() {
        return unit.convert(amount, Unit.platform());
    }

    public FluidVolume plus(FluidVolume other) {
        return new FluidVolume(Math.addExact(amount, other.unit.convert(other.amount, unit)), unit);
    }

    public FluidVolume minus(FluidVolume other) {
        return new FluidVolume(Math.subtractExact(amount, other.unit.convert(other.amount, unit)), unit);
    }

    public long wholeUnitsOf(FluidVolume other) {
        return BigInteger.valueOf(amount).multiply(BigInteger.valueOf(other.unit.perBucket()))
                .divide(BigInteger.valueOf(other.amount).multiply(BigInteger.valueOf(unit.perBucket())))
                .longValueExact();
    }

    public boolean isEmpty() {
        return amount == 0;
    }

    public boolean isLessThan(FluidVolume other) {
        return compareTo(other) < 0;
    }

    public boolean isGreaterThan(FluidVolume other) {
        return compareTo(other) > 0;
    }

    public boolean isAtLeast(FluidVolume other) {
        return compareTo(other) >= 0;
    }

    public boolean isAtMost(FluidVolume other) {
        return compareTo(other) <= 0;
    }

    private int compareTo(FluidVolume other) {
        return BigInteger.valueOf(amount).multiply(BigInteger.valueOf(other.unit.perBucket()))
                .compareTo(BigInteger.valueOf(other.amount).multiply(BigInteger.valueOf(unit.perBucket())));
    }

    public enum Unit implements StringRepresentable {
        BUCKETS(1),
        MILLIBUCKETS(1000),
        DROPLETS(81000),
        BOTTLES(0) {
            @Override
            protected long perBucket() {
                return platform() == DROPLETS ? 3 : 4;
            }
        };

        public static final Codec<Unit> CODEC = StringRepresentable.fromEnum(Unit::values);

        private final long perBucket;

        Unit(long perBucket) {
            this.perBucket = perBucket;
        }

        protected long perBucket() {
            return perBucket;
        }

        public long convert(long amount, Unit target) {
            if (this == target) {
                return amount;
            }

            return BigInteger.valueOf(amount)
                    .multiply(BigInteger.valueOf(target.perBucket()))
                    .divide(BigInteger.valueOf(perBucket()))
                    .longValueExact();
        }

        @Override
        public String getSerializedName() {
            return name().toLowerCase(Locale.ROOT);
        }

        public static Unit platform() {
            return Balm.platform().fluidUnit();
        }
    }
}
