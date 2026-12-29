package net.blay09.mods.balm.fabric.platform.internal;

import net.blay09.mods.balm.platform.BalmHooks;
import net.blay09.mods.balm.nbt.BalmDataHolder;
import net.blay09.mods.balm.world.entity.BalmForcedPoseHolder;
import net.fabricmc.fabric.api.entity.FakePlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.Container;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.Nullable;

public class FabricBalmHooks implements BalmHooks {

    @Override
    public boolean growCrop(ItemStack itemStack, Level level, BlockPos pos, @Nullable Player player) {
        return BoneMealItem.growCrop(itemStack, level, pos);
    }

    @Override
    public CompoundTag getPersistentData(Entity entity) {
        final var balmDataHolder = (BalmDataHolder) entity;
        final var fabricData = balmDataHolder.balm$getFabricBalmData();
        if (fabricData.isEmpty()) {
            // If we have no data, try to import from NeoForge in case the world was migrated
            final var neoForgeData = balmDataHolder.balm$getNeoForgeBalmData();
            if (!neoForgeData.isEmpty()) {
                balmDataHolder.balm$setFabricBalmData(neoForgeData);
                return neoForgeData;
            }

            // If we still have no data, try to import from Forge in case the world was migrated
            final var forgeData = balmDataHolder.balm$getForgeBalmData();
            if (!forgeData.isEmpty()) {
                balmDataHolder.balm$setFabricBalmData(forgeData);
                return forgeData;
            }
        }
        return fabricData;
    }

    @Override
    public boolean isFakePlayer(Player player) {
        return player instanceof FakePlayer;
    }

    @Override
    public @Nullable ItemStackTemplate getCraftingRemainingItem(ItemStack itemStack) {
        return itemStack.getCraftingRemainder();
    }

    @Override
    public @Nullable DyeColor getColor(ItemStack itemStack) {
        return itemStack.get(DataComponents.DYE);
    }

    @Override
    public void firePlayerCraftingEvent(Player player, ItemStack crafted, Container craftMatrix) {
    }

    @Override
    public void setForcedPose(Player player, @Nullable Pose pose) {
        ((BalmForcedPoseHolder) player).balm$setForcedPose(pose);
    }

}
