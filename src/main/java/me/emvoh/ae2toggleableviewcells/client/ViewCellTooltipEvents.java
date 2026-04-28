package me.emvoh.ae2toggleableviewcells.client;

import me.emvoh.ae2toggleableviewcells.util.ViewCellFilterState;
import me.emvoh.ae2toggleableviewcells.util.ViewCellItems;
import me.emvoh.ae2toggleableviewcells.util.ViewCellMessages;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;

import java.util.List;

public final class ViewCellTooltipEvents {
    private static final String GUIDE_HOTKEY_TOOLTIP_KEY = "guideme.guidebook.HoldToShow";

    private ViewCellTooltipEvents() {
    }

    public static void onItemTooltip(ItemTooltipEvent event) {
        List<Component> tooltipComponents = event.getToolTip();
        if (!ViewCellItems.isViewCell(event.getItemStack())
                || event.getItemStack().has(DataComponents.HIDE_ADDITIONAL_TOOLTIP)
                || tooltipComponents.isEmpty()) {
            return;
        }

        insertAfterGuideHint(tooltipComponents,
                ViewCellMessages.createTooltipLine(ViewCellFilterState.isEnabled(event.getItemStack())));
    }

    private static void insertAfterGuideHint(List<Component> tooltipComponents, Component filterLine) {
        for (int i = 1; i < tooltipComponents.size(); i++) {
            if (hasTranslationKey(tooltipComponents.get(i), GUIDE_HOTKEY_TOOLTIP_KEY)) {
                tooltipComponents.add(i + 1, filterLine);
                return;
            }
        }

        tooltipComponents.add(filterLine);
    }

    private static boolean hasTranslationKey(Component component, String key) {
        if (component.getContents() instanceof TranslatableContents contents) {
            if (contents.getKey().equals(key)) {
                return true;
            }

            for (Object arg : contents.getArgs()) {
                if (arg instanceof Component argComponent && hasTranslationKey(argComponent, key)) {
                    return true;
                }
            }
        }

        for (Component sibling : component.getSiblings()) {
            if (hasTranslationKey(sibling, key)) {
                return true;
            }
        }

        return false;
    }
}
