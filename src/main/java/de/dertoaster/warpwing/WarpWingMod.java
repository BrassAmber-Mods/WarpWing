package de.dertoaster.warpwing;

import java.util.Locale;

import de.dertoaster.warpwing.config.WarpWingModConfigHolder;
import de.dertoaster.warpwing.init.WWItems;
import de.dertoaster.warpwing.init.WWSounds;
import net.minecraft.resources.Identifier;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(WarpWingMod.MODID)
public class WarpWingMod {

	public static final String MODID = "warpwing";
	public WarpWingMod(IEventBus modbus, ModContainer modContainer) {
		//Register config
		modContainer.registerConfig(ModConfig.Type.LOCAL, WarpWingModConfigHolder.CONFIG_SPEC, "ww-config.toml");
		WWItems.ITEMS.register(modbus);
		WWSounds.SOUNDS.register(modbus);
	}

	public static Identifier prefix(String value) {
		return Identifier.fromNamespaceAndPath(MODID, value.toLowerCase(Locale.ROOT));
	}

}
