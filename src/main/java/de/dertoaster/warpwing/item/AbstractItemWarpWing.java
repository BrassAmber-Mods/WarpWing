package de.dertoaster.warpwing.item;

import java.util.Set;

import org.apache.commons.lang3.RandomUtils;
import org.apache.commons.lang3.tuple.Pair;

import de.dertoaster.warpwing.config.WarpWingModConfigHolder;
import de.dertoaster.warpwing.init.WWSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.level.Level;

public abstract class AbstractItemWarpWing extends ItemLore {

	public AbstractItemWarpWing(Properties props) {
		super(props);
	}
	
	@Override
	public int getMaxDamage(ItemStack stack) {
		return WarpWingModConfigHolder.CONFIG_SPEC.isLoaded()
				? WarpWingModConfigHolder.CONFIG.wwDurability.get()
				: WarpWingModConfigHolder.CONFIG.wwDurability.getDefault();
	}

	@Override
	public ItemUseAnimation getUseAnimation(ItemStack p_77661_1_) {
		return ItemUseAnimation.BOW;
	}
	
	@Override
	public int getUseDuration(ItemStack p_77626_1_, LivingEntity user) {
		return WarpWingModConfigHolder.CONFIG.wwUseDuration.get();
	}

	protected void performTeleport(ServerPlayer player, ServerLevel respawnDimension, BlockPos respawnPosition) {
		ServerPlayer.RespawnConfig respawnConfig = player.getRespawnConfig();
		float respawnAngle = respawnConfig == null ? 0 : respawnConfig.respawnData().yaw();
		player.teleportTo(respawnDimension, respawnPosition.getX(), respawnPosition.getY(), respawnPosition.getZ(), Set.of(), respawnAngle, 0, true);
		player.sendSystemMessage(Component.translatable("item." + this.getRegistryName().getNamespace() + "." + this.getRegistryName().getPath() + ".teleporting"));
		final Holder<SoundEvent> soundHolder = Holder.direct(WWSounds.ITEM_WARP_WING_WOOSH.get());
		player.connection.send(new ClientboundSoundPacket(soundHolder, SoundSource.PLAYERS, (double) respawnPosition.getX(), (double) respawnPosition.getY(), (double) respawnPosition.getZ(), 1.0F, 1.0F, player.getRandom().nextLong()));
	}
	
	protected Pair<BlockPos, ServerLevel> getRespawnPosition(ServerPlayer player, ServerLevel respawnDimension) {
		if (WarpWingModConfigHolder.CONFIG.wwEnderDimensions.get().contains(player.level().dimensionTypeRegistration().getRegisteredName())) {
			int dMin = WarpWingModConfigHolder.CONFIG.wwRandomTPMinDistance.get();
			int dMax = WarpWingModConfigHolder.CONFIG.wwRandomTPMaxDistance.get();
			
			dMin = Math.min(dMin, dMax);
			dMax = Math.max(dMin, dMax);
			
			int distX = RandomUtils.nextInt(dMin, dMax);
			int distZ = RandomUtils.nextInt(dMin, dMax);
			
			respawnDimension = player.level();
			int y = respawnDimension.dimensionType().logicalHeight();
			BlockPos.MutableBlockPos mutable = new BlockPos.MutableBlockPos(player.getBlockX() + distX, y, player.getBlockZ() + distZ);
			while (mutable.getY() >= respawnDimension.getMinY()) {
				if (!respawnDimension.isEmptyBlock(mutable.below())) {
					break;
				}
				mutable = mutable.move(Direction.DOWN);
			}
			return Pair.of(mutable.above(), respawnDimension);
		}
		ServerPlayer.RespawnConfig respawnConfig = player.getRespawnConfig();
		BlockPos respawnPosition = respawnConfig == null
				? respawnDimension.getLevelData().getRespawnData().pos()
				: respawnConfig.respawnData().pos();
		return Pair.of(respawnPosition, respawnDimension);
	}

	protected boolean canTeleport() {
		return true;
	}
	
	@Override
	public ItemStack finishUsingItem(ItemStack item, Level world, LivingEntity user) {
		if (!this.canTeleport()) {
			return item;
		}
		if (user instanceof ServerPlayer) {
			ServerPlayer player = (ServerPlayer) user;
			ServerLevel respawnDimension = player.level().getServer().getLevel(ServerPlayer.RespawnConfig.getDimensionOrDefault(player.getRespawnConfig()));
			if (respawnDimension == null) {
				return item;
			}
			Pair<BlockPos, ServerLevel> respawnPosition = this.getRespawnPosition(player, respawnDimension);
			if (respawnPosition != null) {
				item.hurtAndBreak(1, user, user.getUsedItemHand().asEquipmentSlot());
				this.performTeleport(player, respawnPosition.getRight(), respawnPosition.getLeft());
			}
		}
		
		return item;
	}
	
	@Override
	public InteractionResult use(Level world, Player player, InteractionHand hand) {
		player.startUsingItem(hand);
		return InteractionResult.CONSUME;
	}
	
	protected abstract ItemStack createReplacement(final ItemStack original);
	protected abstract void onAfterReplacment(final Player holder);
	
	protected void replaceWings(Player holder, Inventory inventory) {
		boolean replaced = false;
		for (int i = 0; i < inventory.getContainerSize(); i++) {
			ItemStack stack = inventory.getItem(i);
			if (stack == null || !(stack.getItem() instanceof AbstractItemWarpWing)) {
				continue;
			}
			AbstractItemWarpWing aiww = (AbstractItemWarpWing)stack.getItem();
			ItemStack replacement = aiww.createReplacement(stack);
			
			inventory.setItem(i, replacement);
			replaced = true;
		}
		if (replaced) {
			this.onAfterReplacment(holder);
		}
	}
	
}
