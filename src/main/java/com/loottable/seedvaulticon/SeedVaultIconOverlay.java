package com.loottable.seedvaulticon;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics2D;

import javax.inject.Inject;

import net.runelite.api.Client;
import net.runelite.api.Perspective;
import net.runelite.api.Point;
import net.runelite.api.coords.LocalPoint;
import net.runelite.api.coords.WorldPoint;
import net.runelite.client.ui.overlay.Overlay;




public class SeedVaultIconOverlay extends Overlay
{ 
    private final SeedVaultIconPlugin plugin;
    private final SeedVaultIconConfig config;
    
	private final Client client;

    @Inject 
    public SeedVaultIconOverlay(SeedVaultIconPlugin plugin, Client client,SeedVaultIconConfig config){
        super(plugin);
        this.plugin = plugin;
        this.client = client;
        this.config = config;
    }

    @Override
    public Dimension render(Graphics2D graphics){
        if (!config.showOverlay() || !plugin.isNearSeedVault()) {
        return null;
    }
        
        WorldPoint seedVaultLocation = plugin.getSeedVaultLocation();
        if(seedVaultLocation == null){
            return null;
        }

        LocalPoint seedVaultLocalPoint = LocalPoint.fromWorld(client, seedVaultLocation);
        if(seedVaultLocalPoint == null){
            return null;
        }

        Point seedVaultCanvasPoint = Perspective.localToCanvas(client, seedVaultLocalPoint, seedVaultLocation.getPlane());
        if(seedVaultCanvasPoint == null){
            return null;
        }
        
        String text = "Seed Vault";
        graphics.setFont(new Font("Arial", Font.BOLD, 12));
        graphics.setColor(Color.GREEN);
        graphics.drawString(text, seedVaultCanvasPoint.getX(), seedVaultCanvasPoint.getY());
        return null;
    }

}
