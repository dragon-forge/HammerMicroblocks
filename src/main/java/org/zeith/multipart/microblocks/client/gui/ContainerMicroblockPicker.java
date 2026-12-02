package org.zeith.multipart.microblocks.client.gui;

import net.minecraft.world.entity.player.*;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.HitResult;
import org.jetbrains.annotations.Nullable;
import org.zeith.multipart.microblocks.HammerMicroblocks;
import org.zeith.multipart.microblocks.api.MicroblockType;
import org.zeith.multipart.microblocks.api.data.MicroblockComponent;
import org.zeith.multipart.microblocks.init.*;

import java.util.*;

public class ContainerMicroblockPicker
		extends StonecutterMenu
{
	public ContainerMicroblockPicker(int pContainerId, Inventory pPlayerInventory, ContainerLevelAccess pAccess, @Nullable HitResult hitResult)
	{
		super(pContainerId, pPlayerInventory, pAccess);
		
		if(pPlayerInventory.player.isCreative())
		{
			var item = pAccess.evaluate((level, pos) ->
					{
						BlockState state = level.getBlockState(pos);
						return hitResult != null ? state.getCloneItemStack(hitResult, level, pos, pPlayerInventory.player) : ItemStack.EMPTY;
					}, ItemStack.EMPTY
			);
			var mcb = MicroblockComponent.get(item);
			if(mcb != null) item = mcb.materialStack();
			container.setItem(0, item);
			container.setChanged();
		}
	}
	
	public List<RecipeHolder<StonecutterRecipe>> getCuttingRecipes(RecipeManager recipeManager, Level pLevel)
	{
		List<RecipeHolder<StonecutterRecipe>> recipes = new ArrayList<>();
		
		ItemStack item = container.getItem(0).copy();
		for(MicroblockType type : HammerMicroblocks.microblockTypes())
		{
			RecipeHolder<StonecutterRecipe> holder = createFakeRecipe(item, type);
			if(holder == null) continue;
			recipes.add(holder);
		}
		
		return recipes;
	}
	
	@Override
	public MenuType<?> getType()
	{
		return MenuTypesHM.MICROBLOCK_PICKER;
	}
	
	@Override
	public boolean stillValid(Player pPlayer)
	{
		return true;
	}
	
	@Override
	public void removed(Player pPlayer)
	{
		if(pPlayer.isCreative())
			container.clearContent();
		super.removed(pPlayer);
	}
	
	@Nullable
	public static RecipeHolder<StonecutterRecipe> createFakeRecipe(ItemStack item, MicroblockType type)
	{
		ItemStack microblock = ItemsHM.MICROBLOCK.forItem(type, item, false);
		if(microblock.isEmpty()) return null;
		var recipeID = HammerMicroblocks.microblockTypes().getKey(type);
		if(recipeID == null) recipeID = HammerMicroblocks.id("undefined");
		return new RecipeHolder<>(recipeID,
				new StonecutterRecipe("", Ingredient.of(item), microblock)
		);
	}
}