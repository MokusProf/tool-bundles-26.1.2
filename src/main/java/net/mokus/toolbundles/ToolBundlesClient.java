package net.mokus.toolbundles;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ClientTooltipComponentCallback;
import net.mokus.toolbundles.item.ToolBundleTooltip;
import net.mokus.toolbundles.item.client.ClientToolBundleTooltip;

public class ToolBundlesClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientTooltipComponentCallback.EVENT.register(component -> {
            if (component instanceof ToolBundleTooltip tooltip) {
                return new ClientToolBundleTooltip(tooltip.contents(), tooltip.maxSlots());
            }
            return null;
        });
    }
}
