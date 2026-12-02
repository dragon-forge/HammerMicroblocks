package org.zeith.multipart.microblocks.contents.items;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import org.zeith.multipart.microblocks.HammerMicroblocks;
import org.zeith.multipart.microblocks.init.MenuTypesHM;

import java.util.List;

public class ItemMicroblockPicker
		extends Item
{
	public ItemMicroblockPicker(Properties pProperties)
	{
		super(pProperties);
		HammerMicroblocks.MICROBLOCKS_TAB.add(this);
	}
	
	@Override
	public InteractionResult useOn(UseOnContext pContext)
	{
		var level = pContext.getLevel();
		var player = pContext.getPlayer();
		var pos = pContext.getClickedPos();
		if(player instanceof ServerPlayer sp)
			MenuTypesHM.openMicroblockPickerForPos(sp, new BlockHitResult(pContext.getClickLocation(), pContext.getClickedFace(), pos, pContext.isInside()));
		return InteractionResult.sidedSuccess(level.isClientSide());
	}
	
	@Override
	public InteractionResultHolder<ItemStack> use(Level pLevel, Player player, InteractionHand pUsedHand)
	{
		if(player instanceof ServerPlayer sp)
			MenuTypesHM.openMicroblockPickerForPos(sp, null);
		return InteractionResultHolder.sidedSuccess(player.getItemInHand(pUsedHand), pLevel.isClientSide());
	}
	
	@Override
	public void appendHoverText(ItemStack pStack, TooltipContext pContext, List<Component> pTooltipComponents, TooltipFlag pTooltipFlag)
	{
		pTooltipComponents.add(Component.translatable(getDescriptionId() + ".desc").withStyle(ChatFormatting.GRAY));
	}
}