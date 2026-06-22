package net.mokus.toolbundles.item;

import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.component.BundleContents;

public record ToolBundleTooltip(BundleContents contents, int maxSlots) implements TooltipComponent {
}
