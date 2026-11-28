package de.dertoaster.warpwing.item;

import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.common.extensions.IItemExtension;
import net.minecraft.core.registries.BuiltInRegistries;

public interface IRegistryNameProvider extends IItemExtension {
	
	public default Identifier getRegistryName() {
		if(this instanceof Item self) {
			return BuiltInRegistries.ITEM.getKey(self);
		}
		return null;
	}
	
	public static Identifier getRegistryNameOf(Item item) {
		return BuiltInRegistries.ITEM.getKey(item);
	}

}
