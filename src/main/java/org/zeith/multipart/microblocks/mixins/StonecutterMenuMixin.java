package org.zeith.multipart.microblocks.mixins;

import com.llamalad7.mixinextras.injector.wrapoperation.*;
import net.minecraft.world.inventory.StonecutterMenu;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.zeith.hammerlib.util.java.Cast;
import org.zeith.multipart.microblocks.client.gui.ContainerMicroblockPicker;

import java.util.List;

@Mixin(StonecutterMenu.class)
public class StonecutterMenuMixin
{
	@WrapOperation(
			method = "setupRecipeList",
			at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/crafting/RecipeManager;getRecipesFor(Lnet/minecraft/world/item/crafting/RecipeType;Lnet/minecraft/world/item/crafting/RecipeInput;Lnet/minecraft/world/level/Level;)Ljava/util/List;")
	)
	protected <I extends RecipeInput, T extends Recipe<I>> List<RecipeHolder<T>> HammerMicroblocks_setupRecipeList(RecipeManager instance, RecipeType<T> pRecipeType, I pInput, Level pLevel, Operation<List<RecipeHolder<T>>> original)
	{
		var ctr = Cast.cast(this, ContainerMicroblockPicker.class);
		if(ctr != null) return Cast.cast(ctr.getCuttingRecipes(instance, pLevel));
		return original.call(instance, pRecipeType, pInput, pLevel);
	}
}