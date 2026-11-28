package de.dertoaster.warpwing.item;

import java.util.function.Consumer;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;

public class ItemLore extends Item implements IRegistryNameProvider {

	public ItemLore(Properties itemProperties) {
		super(itemProperties);
	}

	@Override
	public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay display, Consumer<Component> tooltip, TooltipFlag flagIn) {
		if (this.hasLore(stack)) {
			addHoverTextLogic(tooltip, flagIn, this.getRegistryName().getPath(), this.getRegistryName().getNamespace());
		} else {
			super.appendHoverText(stack, context, display, tooltip, flagIn);
		}
	}

	public static void addHoverTextLogic(Consumer<Component> tooltip, TooltipFlag flagIn, String registryNamePath, String registryNameKey) {
		if (flagIn.hasShiftDown()) {
			tooltip.accept(Component.translatable("item." + registryNameKey + "." + registryNamePath + ".tooltip"));
		} else {
			tooltip.accept(Component.translatable("item." + registryNameKey + ".tooltip.hold_shift"));
		}
	}

	public static void addHoverTextLogic(Item item, Consumer<Component> tooltip, TooltipFlag flagIn) {
		addHoverTextLogic(tooltip, flagIn, IRegistryNameProvider.getRegistryNameOf(item).getPath(), IRegistryNameProvider.getRegistryNameOf(item).getNamespace());
	}

	public boolean hasLore(ItemStack stack) {
		return true;
	}
}
