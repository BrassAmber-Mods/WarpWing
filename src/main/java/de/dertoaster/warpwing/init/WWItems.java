package de.dertoaster.warpwing.init;

import de.dertoaster.warpwing.WarpWingMod;
import de.dertoaster.warpwing.config.WarpWingModConfigHolder;
import de.dertoaster.warpwing.item.ItemBurningWing;
import de.dertoaster.warpwing.item.ItemBurntWing;
import de.dertoaster.warpwing.item.ItemWarpWing;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.Rarity;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredHolder;

public class WWItems {

	public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(Registries.ITEM, WarpWingMod.MODID);
	// Configs load after registration; getMaxDamage supplies the configured durability.
	
	//formatter:off
	public static final DeferredHolder<Item, Item> ITEM_WARP_WING = ITEMS.register(
		"warp_wing", () -> new ItemWarpWing(
			new Properties()
			.stacksTo(1)
			.setNoRepair()
			.durability(WarpWingModConfigHolder.CONFIG.wwDurability.getDefault())
			.rarity(Rarity.RARE)
		)
	);
	
	public static final DeferredHolder<Item, Item> ITEM_BURNING_WING = ITEMS.register(
		"burning_wing", () -> new ItemBurningWing(
			new Properties()
			.stacksTo(1)
			.setNoRepair()
			.durability(WarpWingModConfigHolder.CONFIG.wwDurability.getDefault())
			.rarity(Rarity.EPIC)
		)
	);
	
	public static final DeferredHolder<Item, Item> ITEM_BURNT_WING = ITEMS.register(
		"burnt_wing", () -> new ItemBurntWing(
			new Properties()
			.stacksTo(1)
			.setNoRepair()
			.rarity(Rarity.COMMON)
		)
	);
	//formatter:on
	
	
}
