package me.emvoh.ae2toggleableviewcells;

import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import me.emvoh.ae2toggleableviewcells.event.ViewCellInteractionEvents;
import me.emvoh.ae2toggleableviewcells.network.ModNetwork;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.slf4j.Logger;

@Mod(Main.MODID)
public class Main {
    public static final String MODID = "ae2toggleableviewcells";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static final DeferredRegister.DataComponents DATA_COMPONENTS =
            DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE, MODID);

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Boolean>> FILTER_ENABLED =
            DATA_COMPONENTS.registerComponentType("filter_enabled", builder -> builder
                    .persistent(Codec.BOOL)
                    .networkSynchronized(ByteBufCodecs.BOOL));

    public Main(IEventBus modEventBus) {
        DATA_COMPONENTS.register(modEventBus);
        modEventBus.addListener(ModNetwork::registerPayloads);
        NeoForge.EVENT_BUS.addListener(ViewCellInteractionEvents::onRightClickItem);
    }

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MODID, path);
    }
}
