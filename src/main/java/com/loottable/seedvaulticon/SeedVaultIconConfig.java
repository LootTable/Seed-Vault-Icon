package com.loottable.seedvaulticon;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;

@ConfigGroup(SeedVaultIconConfig.GROUP)
public interface SeedVaultIconConfig extends Config
{
	String GROUP = "seedvaulticon";

	@ConfigItem(
		keyName = "showOverlay",
		name = "Show contract overlay",
		description = "Shows the active farming contract near the Seed Vault"
	)
	default boolean showOverlay()
	{
		return true;
	}

	@ConfigItem(
		keyName = "showUnknownQuantity",
		name = "Show unknown quantity",
		description = "Shows a message when the Seed Vault has not been inspected"
	)
	default boolean showUnknownQuantity()
	{
		return true;
	}
}
