package vazkii.patchouli.client.rei;

import me.shedaniel.rei.api.common.entry.comparison.ItemComparatorRegistry;
import me.shedaniel.rei.api.common.plugins.REICommonPlugin;
import vazkii.patchouli.common.item.PatchouliItems;

public class PatchouliReiPlugin implements REICommonPlugin {
    @Override
    public void registerItemComparators(ItemComparatorRegistry registry) {
        registry.registerComponents(PatchouliItems.BOOK.value());
    }
}
