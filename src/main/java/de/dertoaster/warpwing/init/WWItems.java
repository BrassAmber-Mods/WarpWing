package de.dertoaster.warpwing.init;

import de.dertoaster.warpwing.WarpWingMod;
import de.dertoaster.warpwing.config.WarpWingModConfigHolder;
import de.dertoaster.warpwing.item.ItemBurningWing;
import de.dertoaster.warpwing.item.ItemBurntWing;
import de.dertoaster.warpwing.item.ItemWarpWing;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.Rarity;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class WWItems {

	public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(WarpWingMod.MODID);
	// Configs load after registration; getMaxDamage supplies the configured durability.

	public static final DeferredItem<ItemWarpWing> ITEM_WARP_WING = ITEMS.registerItem(
		"warp_wing", ItemWarpWing::new, () -> new Properties()
			.stacksTo(1)
			.setNoCombineRepair()
			.durability(WarpWingModConfigHolder.CONFIG.wwDurability.getDefault())
			.rarity(Rarity.RARE)
	);

	public static final DeferredItem<ItemBurningWing> ITEM_BURNING_WING = ITEMS.registerItem(
		"burning_wing", ItemBurningWing::new, () -> new Properties()
			.stacksTo(1)
			.setNoCombineRepair()
			.durability(WarpWingModConfigHolder.CONFIG.wwDurability.getDefault())
			.rarity(Rarity.EPIC)
	);

	public static final DeferredItem<ItemBurntWing> ITEM_BURNT_WING = ITEMS.registerItem(
		"burnt_wing", ItemBurntWing::new, () -> new Properties()
			.stacksTo(1)
			.setNoCombineRepair()
			.rarity(Rarity.COMMON)
	);
}
