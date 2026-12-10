package com.loottable.seedvaulticon;

import javax.inject.Inject;

import com.google.inject.Provides;

import net.runelite.api.Client;
import net.runelite.api.Player;
import net.runelite.api.coords.WorldPoint;
import net.runelite.api.events.GameObjectDespawned;
import net.runelite.api.events.GameObjectSpawned;
import net.runelite.api.gameval.ObjectID;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.ui.overlay.OverlayManager;


@PluginDescriptor(
	name = "Seed Vault Icon",
	description = "Shows the active Farming Guild contract above the Seed Vault",
	tags = {"farming", "contract", "seed", "vault", "overlay"}
)
public class SeedVaultIconPlugin extends Plugin
{
	@Inject
	private SeedVaultIconConfig config;

	@Inject
	private OverlayManager overlayManager;

	@Inject
	private SeedVaultIconOverlay seedVaultIconOverlay;
    
	@Override
    protected void startUp() throws Exception
    {
		overlayManager.add(seedVaultIconOverlay);
    }

	@Override
    protected void shutDown() throws Exception
    {
		overlayManager.remove(seedVaultIconOverlay);
    }

	@Provides
	SeedVaultIconConfig provideConfig(ConfigManager configManager)
	{
		return configManager.getConfig(SeedVaultIconConfig.class);
	}

	private WorldPoint seedVaultLocation;

	@Inject
	private Client client;

	@Subscribe
	public void onGameObjectSpawned(GameObjectSpawned event)
	{
		if (event.getGameObject() == null) return; 
		if (event.getGameObject().getId() == ObjectID.KEBOS_FARMING_GUILD_SEED_VAULT)
		{
			seedVaultLocation = event.getGameObject().getWorldLocation();
		}
	}

	@Subscribe
	public void onGameObjectDespawned(GameObjectDespawned event)
	{
		if (event.getGameObject() == null) return; 
		if (event.getGameObject().getId() == ObjectID.KEBOS_FARMING_GUILD_SEED_VAULT)
		{
			seedVaultLocation = null;
		}
	}

	private static final int SEED_VAULT_DISPLAY_DISTANCE = 20;

	public boolean isNearSeedVault()
	{
		Player player = client.getLocalPlayer();
		return player != null
			&& seedVaultLocation != null
			&& player.getWorldLocation().distanceTo(seedVaultLocation) <= SEED_VAULT_DISPLAY_DISTANCE;
	}

	public WorldPoint getSeedVaultLocation()
	{
		return seedVaultLocation;
	}

}
