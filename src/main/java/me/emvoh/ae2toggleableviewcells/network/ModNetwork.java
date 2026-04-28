package me.emvoh.ae2toggleableviewcells.network;

import me.emvoh.ae2toggleableviewcells.Main;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;

public final class ModNetwork {
    private ModNetwork() {
    }

    public static void registerPayloads(RegisterPayloadHandlersEvent event) {
        event.registrar(Main.MODID)
                .playToServer(
                        ToggleHeldViewCellPayload.TYPE,
                        ToggleHeldViewCellPayload.STREAM_CODEC,
                        ToggleHeldViewCellPayload::handle)
                .playToServer(
                        ToggleViewCellSlotPayload.TYPE,
                        ToggleViewCellSlotPayload.STREAM_CODEC,
                        ToggleViewCellSlotPayload::handle);
    }
}
