package me.emvoh.ae2toggleableviewcells.event;

import me.emvoh.ae2toggleableviewcells.network.ToggleHeldViewCellPayload;
import me.emvoh.ae2toggleableviewcells.util.ViewCellItems;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.network.PacketDistributor;

public final class ViewCellInteractionEvents {
    private ViewCellInteractionEvents() {
    }

    public static void onRightClickItem(PlayerInteractEvent.RightClickItem event) {
        Player player = event.getEntity();
        ItemStack stack = event.getItemStack();
        if (!ViewCellItems.isViewCell(stack) || !player.isSecondaryUseActive()) {
            return;
        }

        if (event.getLevel().isClientSide()) {
            PacketDistributor.sendToServer(new ToggleHeldViewCellPayload(event.getHand()));
        }

        event.setCancellationResult(InteractionResult.sidedSuccess(event.getLevel().isClientSide()));
        event.setCanceled(true);
    }
}
