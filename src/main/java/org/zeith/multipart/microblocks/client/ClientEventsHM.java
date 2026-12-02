package org.zeith.multipart.microblocks.client;

import net.minecraft.client.gui.screens.inventory.StonecutterScreen;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import org.zeith.multipart.microblocks.init.MenuTypesHM;

@EventBusSubscriber(Dist.CLIENT)
public class ClientEventsHM
{
	@SubscribeEvent
	public static void registerMenuScreens(RegisterMenuScreensEvent e)
	{
		e.register(MenuTypesHM.MICROBLOCK_PICKER, StonecutterScreen::new);
	}
}