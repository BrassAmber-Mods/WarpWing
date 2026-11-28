package de.dertoaster.warpwing.init;

import de.dertoaster.warpwing.WarpWingMod;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredHolder;

public class WWSounds {

	public static final DeferredRegister<SoundEvent> SOUNDS = DeferredRegister.create(Registries.SOUND_EVENT, WarpWingMod.MODID);

	// public static final SoundEvent ITEM_WARP_WING_WOOSH = createEvent("item.warpwing.woosh");

	// formatter:off
	public static final DeferredHolder<SoundEvent, SoundEvent> ITEM_WARP_WING_WOOSH = SOUNDS.register("item.warpwing.woosh", () -> SoundEvent.createFixedRangeEvent(WarpWingMod.prefix("item.warpwing.woosh"), 8.0F));
	// formatter:on

}
