package com.loottable.seedvaulticon;

import java.util.Optional;

public final class ContractState
{
	private final String cropName;
	private final int requiredItemId;
	private final String requiredItemName;
	private final Optional<Integer> seedVaultQuantity;

	private ContractState(String cropName, int requiredItemId, String requiredItemName,
		Optional<Integer> seedVaultQuantity)
	{
		this.cropName = cropName;
		this.requiredItemId = requiredItemId;
		this.requiredItemName = requiredItemName;
		this.seedVaultQuantity = seedVaultQuantity;
	}

	public static ContractState unknownQuantity(String cropName, int requiredItemId, String requiredItemName)
	{
		return new ContractState(cropName, requiredItemId, requiredItemName, Optional.empty());
	}

	public static ContractState knownQuantity(String cropName, int requiredItemId, String requiredItemName, int quantity)
	{
		if (quantity < 0)
		{
			throw new IllegalArgumentException("Seed Vault quantity cannot be negative");
		}

		return new ContractState(cropName, requiredItemId, requiredItemName, Optional.of(quantity));
	}

	public String getCropName()
	{
		return cropName;
	}

	public int getRequiredItemId()
	{
		return requiredItemId;
	}

	public String getRequiredItemName()
	{
		return requiredItemName;
	}

	public Optional<Integer> getSeedVaultQuantity()
	{
		return seedVaultQuantity;
	}
}
