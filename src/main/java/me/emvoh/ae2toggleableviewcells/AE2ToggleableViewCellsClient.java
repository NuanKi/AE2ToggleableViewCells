package me.emvoh.ae2toggleableviewcells;

import appeng.items.storage.ViewCellItem;
import me.emvoh.ae2toggleableviewcells.client.ToggleableViewCellModel;
import me.emvoh.ae2toggleableviewcells.client.ViewCellTooltipEvents;
import me.emvoh.ae2toggleableviewcells.util.ViewCellFilterState;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.client.event.ModelEvent;

import javax.annotation.Nullable;

@Mod(value = Main.MODID, dist = Dist.CLIENT)
public class AE2ToggleableViewCellsClient {
    private static final ModelResourceLocation DISABLED_MODEL = ModelResourceLocation.standalone(
            ResourceLocation.fromNamespaceAndPath(Main.MODID, "item/view_cell_disabled"));

    public AE2ToggleableViewCellsClient(IEventBus modEventBus) {
        modEventBus.addListener(AE2ToggleableViewCellsClient::onRegisterAdditionalModels);
        modEventBus.addListener(AE2ToggleableViewCellsClient::onModifyBakingResult);
        NeoForge.EVENT_BUS.addListener(ViewCellTooltipEvents::onItemTooltip);
    }

    public static void onRegisterAdditionalModels(ModelEvent.RegisterAdditional event) {
        event.register(DISABLED_MODEL);
    }

    public static void onModifyBakingResult(ModelEvent.ModifyBakingResult event) {
        BakedModel disabledModel = event.getModels().get(DISABLED_MODEL);
        if (disabledModel == null) {
            Main.LOGGER.warn("Missing disabled View Cell model: {}", DISABLED_MODEL);
            return;
        }

        for (Item item : BuiltInRegistries.ITEM) {
            if (!(item instanceof ViewCellItem)) {
                continue;
            }

            ResourceLocation itemId = BuiltInRegistries.ITEM.getKey(item);
            ModelResourceLocation modelId = ModelResourceLocation.inventory(itemId);
            BakedModel baseModel = event.getModels().get(modelId);
            if (baseModel != null) {
                event.getModels().put(modelId, new ToggleableViewCellModel(baseModel, disabledModel));
            }
        }
    }

    public static ItemOverrides createOverrides(BakedModel baseModel, BakedModel disabledModel) {
        return new ItemOverrides() {
            @Override
            public BakedModel resolve(BakedModel model, ItemStack stack, @Nullable ClientLevel level,
                                      @Nullable LivingEntity entity, int seed) {
                if (!ViewCellFilterState.isEnabled(stack)) {
                    return disabledModel.getOverrides().resolve(disabledModel, stack, level, entity, seed);
                }

                return baseModel.getOverrides().resolve(baseModel, stack, level, entity, seed);
            }
        };
    }
}
