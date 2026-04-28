package me.emvoh.ae2toggleableviewcells.mixin;

import appeng.menu.me.common.MEStorageMenu;
import me.emvoh.ae2toggleableviewcells.util.ViewCellFilterState;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;
import java.util.stream.Collectors;

@Mixin(value = MEStorageMenu.class, remap = false)
public abstract class MixinMEStorageMenuViewCells {
    @Inject(method = "getViewCells", at = @At("RETURN"), cancellable = true)
    private void ae2toggleableviewcells$hideDisabledViewCells(CallbackInfoReturnable<List<ItemStack>> cir) {
        cir.setReturnValue(cir.getReturnValue().stream()
                .filter(ViewCellFilterState::isEnabled)
                .collect(Collectors.toList()));
    }
}
