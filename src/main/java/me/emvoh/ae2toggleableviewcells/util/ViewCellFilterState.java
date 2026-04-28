package me.emvoh.ae2toggleableviewcells.util;

import me.emvoh.ae2toggleableviewcells.Main;
import net.minecraft.world.item.ItemStack;

public final class ViewCellFilterState {
    private ViewCellFilterState() {
    }

    public static boolean isEnabled(ItemStack stack) {
        if (stack.isEmpty()) {
            return true;
        }

        return stack.getOrDefault(Main.FILTER_ENABLED, true);
    }

    public static boolean toggle(ItemStack stack) {
        boolean newState = !isEnabled(stack);
        setEnabled(stack, newState);
        return newState;
    }

    public static void setEnabled(ItemStack stack, boolean enabled) {
        if (stack.isEmpty()) {
            return;
        }

        if (enabled) {
            stack.remove(Main.FILTER_ENABLED);
        } else {
            stack.set(Main.FILTER_ENABLED, false);
        }
    }
}
