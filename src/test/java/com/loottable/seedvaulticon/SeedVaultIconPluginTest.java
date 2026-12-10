package com.loottable.seedvaulticon;

import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;

public final class SeedVaultIconPluginTest
{
	private SeedVaultIconPluginTest()
	{
	}

	public static void main(String[] args) throws Exception
	{
		ExternalPluginManager.loadBuiltin(SeedVaultIconPlugin.class);
		RuneLite.main(args);
	}
}
