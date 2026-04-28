package me.emvoh.ae2toggleableviewcells.network;

import appeng.menu.SlotSemantics;
import appeng.menu.me.common.MEStorageMenu;
import me.emvoh.ae2toggleableviewcells.Main;
import me.emvoh.ae2toggleableviewcells.util.ViewCellFilterState;
import me.emvoh.ae2toggleableviewcells.util.ViewCellItems;
import me.emvoh.ae2toggleableviewcells.util.ViewCellMessages;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record ToggleViewCellSlotPayload(int containerId, int slotIndex) implements CustomPacketPayload {
    public static final Type<ToggleViewCellSlotPayload> TYPE =
            new Type<>(Main.id("toggle_view_cell_slot"));
    public static final StreamCodec<RegistryFriendlyByteBuf, ToggleViewCellSlotPayload> STREAM_CODEC =
            StreamCodec.ofMember(ToggleViewCellSlotPayload::write, ToggleViewCellSlotPayload::decode);

    public static ToggleViewCellSlotPayload decode(RegistryFriendlyByteBuf buffer) {
        return new ToggleViewCellSlotPayload(buffer.readVarInt(), buffer.readVarInt());
    }

    public void write(RegistryFriendlyByteBuf buffer) {
        buffer.writeVarInt(this.containerId);
        buffer.writeVarInt(this.slotIndex);
    }

    @Override
    public Type<ToggleViewCellSlotPayload> type() {
        return TYPE;
    }

    public static void handle(ToggleViewCellSlotPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (context.player() instanceof ServerPlayer player) {
                toggleViewCellSlot(player, payload);
            }
        });
    }

    private static void toggleViewCellSlot(ServerPlayer player, ToggleViewCellSlotPayload payload) {
        AbstractContainerMenu container = player.containerMenu;
        if (container.containerId != payload.containerId()
                || !(container instanceof MEStorageMenu menu)
                || player.isCreative()
                || !container.getCarried().isEmpty()
                || payload.slotIndex() < 0
                || payload.slotIndex() >= container.slots.size()) {
            return;
        }

        Slot slot = container.getSlot(payload.slotIndex());
        if (menu.getSlotSemantic(slot) != SlotSemantics.VIEW_CELL || !slot.mayPickup(player)) {
            return;
        }

        ItemStack inSlot = slot.getItem();
        if (!ViewCellItems.isViewCell(inSlot)) {
            return;
        }

        ItemStack updated = inSlot.copy();
        boolean newState = ViewCellFilterState.toggle(updated);
        slot.set(updated);
        slot.setChanged();

        player.displayClientMessage(ViewCellMessages.createToggleMessage(newState), true);
        container.broadcastChanges();
    }
}
