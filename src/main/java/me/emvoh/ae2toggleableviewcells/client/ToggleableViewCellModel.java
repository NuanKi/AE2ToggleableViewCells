package me.emvoh.ae2toggleableviewcells.client;

import me.emvoh.ae2toggleableviewcells.AE2ToggleableViewCellsClient;
import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.client.resources.model.BakedModel;
import net.neoforged.neoforge.client.model.BakedModelWrapper;

public class ToggleableViewCellModel extends BakedModelWrapper<BakedModel> {
    private final ItemOverrides overrides;

    public ToggleableViewCellModel(BakedModel baseModel, BakedModel disabledModel) {
        super(baseModel);
        this.overrides = AE2ToggleableViewCellsClient.createOverrides(baseModel, disabledModel);
    }

    @Override
    public ItemOverrides getOverrides() {
        return this.overrides;
    }
}
