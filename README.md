# Seed Vault Icon

A RuneLite plugin for showing the seed or sapling needed for your active Farming Guild contract above the Seed Vault.

The goal is to offer a few ways to display the icon: a four-direction sprite, an icon that turns to face the player, and a spinning item-style icon. Icon size will be adjustable.

Right now, the plugin detects the Seed Vault and draws a placeholder label above it when the player is nearby. Contract detection and icon rendering are still in progress.

## Development

This is a Java 11 Gradle project. The developer client launcher is `SeedVaultIconPluginTest` in `src/test/java`.
