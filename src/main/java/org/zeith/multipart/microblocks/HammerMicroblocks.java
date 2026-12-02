package org.zeith.multipart.microblocks;

import net.minecraft.core.Registry;
import net.minecraft.resources.*;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.NewRegistryEvent;
import org.slf4j.*;
import org.zeith.api.registry.MappedRegistryBuilder;
import org.zeith.hammerlib.api.items.CreativeTab;
import org.zeith.hammerlib.core.adapter.LanguageAdapter;
import org.zeith.hammerlib.proxy.HLConstants;
import org.zeith.hammerlib.util.mcf.Resources;
import org.zeith.multipart.microblocks.api.MicroblockType;
import org.zeith.multipart.microblocks.init.ItemsHM;

@Mod(HammerMicroblocks.MOD_ID)
public class HammerMicroblocks
{
	public static final Logger LOG = LoggerFactory.getLogger(HammerMicroblocks.class);
	public static final String MOD_ID = "hammermicroblocks";
	
	private static Registry<MicroblockType> MICROBLOCK_TYPE_REGISTRY;
	public static final ResourceKey<? extends Registry<MicroblockType>> MICROBLOCK_TYPE = ResourceKey.createRegistryKey(id("mcb_types"));
	
	@CreativeTab.RegisterTab
	public static final CreativeTab MICROBLOCKS_TAB = new CreativeTab(id("parts"),
			builder -> builder
					.icon(() -> new ItemStack(ItemsHM.DIAMOND_SAW))
					.withTabsBefore(HLConstants.HL_TAB.id())
	);
	
	public HammerMicroblocks(IEventBus modBus)
	{
		GradleBuild.construct(getClass());
		modBus.addListener(GradleBuild::fingerprint);
		
		LanguageAdapter.registerMod(MOD_ID);
		
		modBus.addListener(this::newRegistries);
	}
	
	private void newRegistries(NewRegistryEvent e)
	{
		MICROBLOCK_TYPE_REGISTRY = e.create(new MappedRegistryBuilder<>(MicroblockType.class, MICROBLOCK_TYPE).sync(false));
	}
	
	public static ResourceLocation id(String path)
	{
		return Resources.location(MOD_ID, path);
	}
	
	public static Registry<MicroblockType> microblockTypes()
	{
		return MICROBLOCK_TYPE_REGISTRY;
	}
}