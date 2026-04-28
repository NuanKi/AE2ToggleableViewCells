package me.emvoh.ae2toggleableviewcells.util;

import appeng.items.storage.ViewCellItem;
import net.minecraft.world.item.ItemStack;

public final class ViewCellItems {
    private ViewCellItems() {
    }

    public static boolean isViewCell(ItemStack stack) {
        return !stack.isEmpty() && stack.getItem() instanceof ViewCellItem;
    }
}
