package net.mokus.toolbundles.item;

import net.minecraft.client.gui.screens.inventory.tooltip.ClientBundleTooltip;
import net.minecraft.core.component.DataComponents;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.SlotAccess;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickAction;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.inventory.tooltip.BundleTooltip;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.BundleItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.component.BundleContents;
import net.minecraft.world.item.component.TooltipDisplay;
import org.apache.commons.lang3.math.Fraction;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ToolBundleItem extends BundleItem {
    private static final int FULL_BAR_COLOR = ARGB.colorFromFloat(1.0F, 1.0F, 0.33F, 0.33F);
    private static final int BAR_COLOR = ARGB.colorFromFloat(1.0F, 0.44F, 0.53F, 1.0F);
    private final int maxSlots;

    public ToolBundleItem(Properties properties, int maxSlots) {
        super(properties);
        this.maxSlots = maxSlots;
    }

    private boolean isAllowed(ItemStack stack) {
        return stack.getMaxStackSize() == 1
                && !(stack.getItem() instanceof BundleItem);
    }

    @Override
    public boolean overrideOtherStackedOnMe(ItemStack self, ItemStack other, Slot slot, ClickAction clickAction, Player player, SlotAccess carriedItem) {
        if (clickAction == ClickAction.SECONDARY && other.isEmpty()) {
            return super.overrideOtherStackedOnMe(self, other, slot, clickAction, player, carriedItem);
        }
        if (clickAction != ClickAction.PRIMARY || other.isEmpty()) return false;

        if (!isAllowed(other)) {
            player.playSound(SoundEvents.BUNDLE_INSERT_FAIL, 1.0F, 1.0F);
            return true;
        }

        BundleContents contents = self.getOrDefault(DataComponents.BUNDLE_CONTENTS, BundleContents.EMPTY);
        if (contents.size() >= maxSlots) {
            player.playSound(SoundEvents.BUNDLE_INSERT_FAIL, 1.0F, 1.0F);
            return true;
        }

        List<ItemStackTemplate> items = new ArrayList<>(contents.items());
        items.addFirst(ItemStackTemplate.fromNonEmptyStack(other.split(1)));
        self.set(DataComponents.BUNDLE_CONTENTS, new BundleContents(items));
        player.playSound(SoundEvents.BUNDLE_INSERT, 0.8F, 0.8F + player.level().getRandom().nextFloat() * 0.4F);
        broadcastChangesOnContainerMenu(player);
        return true;
    }

    @Override
    public boolean overrideStackedOnOther(ItemStack self, Slot slot, ClickAction clickAction, Player player) {
        if (clickAction != ClickAction.PRIMARY || slot.getItem().isEmpty()) return false;

        ItemStack other = slot.getItem();
        if (!isAllowed(other)) {
            player.playSound(SoundEvents.BUNDLE_INSERT_FAIL, 1.0F, 1.0F);
            return true;
        }

        BundleContents contents = self.getOrDefault(DataComponents.BUNDLE_CONTENTS, BundleContents.EMPTY);
        if (contents.size() >= maxSlots) {
            player.playSound(SoundEvents.BUNDLE_INSERT_FAIL, 1.0F, 1.0F);
            return true;
        }

        List<ItemStackTemplate> items = new ArrayList<>(contents.items());
        items.addFirst(ItemStackTemplate.fromNonEmptyStack(slot.safeTake(1, 1, player)));
        self.set(DataComponents.BUNDLE_CONTENTS, new BundleContents(items));
        player.playSound(SoundEvents.BUNDLE_INSERT, 0.8F, 0.8F + player.level().getRandom().nextFloat() * 0.4F);
        broadcastChangesOnContainerMenu(player);
        return true;
    }

    private void broadcastChangesOnContainerMenu(Player player) {
        player.containerMenu.slotsChanged(player.getInventory());
    }

    private static void playInsertFailSound(final Entity entity) {
        entity.playSound(SoundEvents.BUNDLE_INSERT_FAIL, 1.0F, 1.0F);
    }

    @Override
    public boolean isBarVisible(ItemStack stack) {
        BundleContents contents = stack.getOrDefault(DataComponents.BUNDLE_CONTENTS, BundleContents.EMPTY);
        return !contents.isEmpty();
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        BundleContents contents = stack.getOrDefault(DataComponents.BUNDLE_CONTENTS, BundleContents.EMPTY);
        return Math.min(1 + Mth.mulAndTruncate(Fraction.getFraction(contents.size(), maxSlots), 12), 13);
    }

    @Override
    public int getBarColor(ItemStack stack) {
        BundleContents contents = stack.getOrDefault(DataComponents.BUNDLE_CONTENTS, BundleContents.EMPTY);
        return contents.size() >= maxSlots ? FULL_BAR_COLOR : BAR_COLOR;
    }

    @Override
    public Optional<TooltipComponent> getTooltipImage(ItemStack bundle) {
        TooltipDisplay display = bundle.getOrDefault(DataComponents.TOOLTIP_DISPLAY, TooltipDisplay.DEFAULT);
        return !display.shows(DataComponents.BUNDLE_CONTENTS)
                ? Optional.empty()
                : Optional.ofNullable(bundle.get(DataComponents.BUNDLE_CONTENTS))
                .map(contents -> new ToolBundleTooltip(contents, maxSlots));
    }
}
