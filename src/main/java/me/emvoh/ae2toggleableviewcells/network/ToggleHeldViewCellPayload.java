package me.emvoh.ae2toggleableviewcells.network;

import me.emvoh.ae2toggleableviewcells.Main;
import me.emvoh.ae2toggleableviewcells.util.ViewCellFilterState;
import me.emvoh.ae2toggleableviewcells.util.ViewCellItems;
import me.emvoh.ae2toggleableviewcells.util.ViewCellMessages;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record ToggleHeldViewCellPayload(InteractionHand hand) implements CustomPacketPayload {
    public static final Type<ToggleHeldViewCellPayload> TYPE =
            new Type<>(Main.id("toggle_held_view_cell"));
    public static final StreamCodec<RegistryFriendlyByteBuf, ToggleHeldViewCellPayload> STREAM_CODEC =
            StreamCodec.ofMember(ToggleHeldViewCellPayload::write, ToggleHeldViewCellPayload::decode);

    public static ToggleHeldViewCellPayload decode(RegistryFriendlyByteBuf buffer) {
        return new ToggleHeldViewCellPayload(buffer.readEnum(InteractionHand.class));
    }

    public void write(RegistryFriendlyByteBuf buffer) {
        buffer.writeEnum(this.hand);
    }

    @Override
    public Type<ToggleHeldViewCellPayload> type() {
        return TYPE;
    }

    public static void handle(ToggleHeldViewCellPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (context.player() instanceof ServerPlayer player) {
                toggleHeldViewCell(player, payload.hand());
            }
        });
    }

    private static void toggleHeldViewCell(ServerPlayer player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!ViewCellItems.isViewCell(stack) || !player.isSecondaryUseActive()) {
            return;
        }

        boolean newState = ViewCellFilterState.toggle(stack);
        player.displayClientMessage(ViewCellMessages.createToggleMessage(newState), true);
        player.inventoryMenu.sendAllDataToRemote();
    }
}
