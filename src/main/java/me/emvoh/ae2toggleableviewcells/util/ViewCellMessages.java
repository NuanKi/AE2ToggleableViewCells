package me.emvoh.ae2toggleableviewcells.util;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;

public final class ViewCellMessages {
    private ViewCellMessages() {
    }

    public static Component createToggleMessage(boolean enabled) {
        Component state = Component.translatable(enabled
                        ? "chat.ae2toggleableviewcells.view_cell.state.enabled"
                        : "chat.ae2toggleableviewcells.view_cell.state.disabled")
                .withStyle(enabled ? ChatFormatting.GREEN : ChatFormatting.RED);

        return Component.translatable("chat.ae2toggleableviewcells.view_cell.filter_prefix").append(state);
    }

    public static Component createTooltipLine(boolean enabled) {
        Component state = Component.translatable(enabled
                        ? "tooltip.ae2toggleableviewcells.view_cell.state.enabled"
                        : "tooltip.ae2toggleableviewcells.view_cell.state.disabled")
                .withStyle(enabled ? ChatFormatting.GREEN : ChatFormatting.RED);

        return Component.translatable("tooltip.ae2toggleableviewcells.view_cell.filter", state)
                .withStyle(ChatFormatting.GRAY);
    }
}
