package me.emvoh.ae2toggleableviewcells.mixin;

import appeng.items.storage.ViewCellItem;
import me.emvoh.ae2toggleableviewcells.util.ViewCellFilterState;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import java.util.Collection;
import java.util.stream.Collectors;

@Mixin(value = ViewCellItem.class, remap = false)
public abstract class MixinViewCellItemCreateFilter {
    @ModifyVariable(method = "createFilter", at = @At("HEAD"), argsOnly = true)
    private static Collection<ItemStack> ae2toggleableviewcells$skipDisabledViewCells(Collection<ItemStack> viewCells) {
        return viewCells.stream()
                .filter(stack -> stack == null || ViewCellFilterState.isEnabled(stack))
                .collect(Collectors.toList());
    }
}
