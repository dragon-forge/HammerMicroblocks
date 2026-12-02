package org.zeith.multipart.microblocks.init;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.inventory.*;
import net.minecraft.world.phys.*;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import org.jetbrains.annotations.Nullable;
import org.zeith.hammerlib.annotations.*;
import org.zeith.multipart.microblocks.client.gui.ContainerMicroblockPicker;

@SimplyRegister
public interface MenuTypesHM
{
	@RegistryName("tile_container")
	MenuType<ContainerMicroblockPicker> MICROBLOCK_PICKER = IMenuTypeExtension.create((windowId, playerInv, extraData) ->
			{
				var hit = extraData.readBoolean() ? extraData.readBlockHitResult() : null;
				return new ContainerMicroblockPicker(windowId, playerInv, createToolLevelAccess(playerInv.player, hit), hit);
			}
	);
	
	@SuppressWarnings("AnonymousClassesInsideSimplyRegisters")
	static void openMicroblockPickerForPos(ServerPlayer mp, @Nullable BlockHitResult hitResult)
	{
		mp.openMenu(new MenuProvider()
					{
						@Override
						public Component getDisplayName()
						{
							return ItemsHM.MICROBLOCK_PICKER.getDescription();
						}
						
						@Override
						public AbstractContainerMenu createMenu(int windowId, Inventory playerInv, Player player)
						{
							return new ContainerMicroblockPicker(windowId, playerInv, createToolLevelAccess(player, hitResult), hitResult);
						}
					}, buf ->
				{
					buf.writeBoolean(hitResult != null);
					if(hitResult != null)
						buf.writeBlockHitResult(hitResult);
				}
		);
	}
	
	static ContainerLevelAccess createToolLevelAccess(Player player, @Nullable BlockHitResult hit)
	{
		ContainerLevelAccess ctrLevAccess = hit != null ? ContainerLevelAccess.create(player.level(), hit.getBlockPos()) : null;
		if(ctrLevAccess == null)
		{
			Vec3 move = player.getLookAngle().scale(2);
			var targetPos = BlockPos.containing(player.getEyePosition().add(move));
			ctrLevAccess = ContainerLevelAccess.create(player.level(), targetPos);
		}
		return ctrLevAccess;
	}
}
