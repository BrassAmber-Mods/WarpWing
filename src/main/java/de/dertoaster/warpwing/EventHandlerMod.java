package de.dertoaster.warpwing;

import de.dertoaster.warpwing.init.WWItems;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;

@EventBusSubscriber(modid = WarpWingMod.MODID)
public class EventHandlerMod {
	
	@SubscribeEvent
	public static void assignItemsToTabs(BuildCreativeModeTabContentsEvent event) {
		if (event.getTabKey().equals(CreativeModeTabs.TOOLS_AND_UTILITIES)) {
			event.accept(WWItems.ITEM_WARP_WING.get());
			event.accept(WWItems.ITEM_BURNING_WING.get());
			event.accept(WWItems.ITEM_BURNT_WING.get());
		}
	}
	
}
