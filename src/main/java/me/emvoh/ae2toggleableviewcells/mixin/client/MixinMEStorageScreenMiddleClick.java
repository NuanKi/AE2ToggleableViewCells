package me.emvoh.ae2toggleableviewcells.mixin.client;

import appeng.client.gui.AEBaseScreen;
import appeng.menu.SlotSemantics;
import appeng.menu.me.common.MEStorageMenu;
import me.emvoh.ae2toggleableviewcells.network.ToggleViewCellSlotPayload;
import me.emvoh.ae2toggleableviewcells.util.ViewCellItems;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.inventory.Slot;
import net.neoforged.neoforge.network.PacketDistributor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = appeng.client.gui.me.common.MEStorageScreen.class, remap = false)
public abstract class MixinMEStorageScreenMiddleClick {
    @Inject(method = "mouseClicked", at = @At("HEAD"), cancellable = true)
    private void ae2toggleableviewcells$sendMiddleClickForViewCells(double mouseX, double mouseY, int button,
                                                                   CallbackInfoReturnable<Boolean> cir) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        if (player == null || player.isCreative()) {
            return;
        }

        if (!minecraft.options.keyPickItem.matchesMouse(button)) {
            return;
        }

        AEBaseScreen<?> screen = (AEBaseScreen<?>) (Object) this;
        MEStorageMenu menu = (MEStorageMenu) screen.getMenu();
        if (!menu.getCarried().isEmpty()) {
            return;
        }

        Slot slot = findSlot(menu, screen.getGuiLeft(), screen.getGuiTop(), mouseX, mouseY);
        if (slot == null || menu.getSlotSemantic(slot) != SlotSemantics.VIEW_CELL) {
            return;
        }

        if (!ViewCellItems.isViewCell(slot.getItem())) {
            return;
        }

        int slotIndex = menu.slots.indexOf(slot);
        if (slotIndex < 0) {
            return;
        }

        PacketDistributor.sendToServer(new ToggleViewCellSlotPayload(menu.containerId, slotIndex));
        cir.setReturnValue(true);
    }

    private static Slot findSlot(MEStorageMenu menu, int left, int top, double mouseX, double mouseY) {
        double relativeX = mouseX - left;
        double relativeY = mouseY - top;

        for (Slot slot : menu.slots) {
            if (slot.isActive()
                    && relativeX >= slot.x - 1
                    && relativeX < slot.x + 17
                    && relativeY >= slot.y - 1
                    && relativeY < slot.y + 17) {
                return slot;
            }
        }

        return null;
    }
}
