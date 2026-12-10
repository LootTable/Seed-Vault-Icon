package com.loottable.seedvaulticon;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class ContractStateTest
{
	@Test
	public void startsWithUnknownSeedVaultQuantity()
	{
		ContractState state = ContractState.unknownQuantity("Maple tree", 1, "Maple sapling");

		assertFalse(state.getSeedVaultQuantity().isPresent());
	}

	@Test
	public void storesKnownSeedVaultQuantity()
	{
		ContractState state = ContractState.knownQuantity("Maple tree", 1, "Maple sapling", 3);

		assertTrue(state.getSeedVaultQuantity().isPresent());
		assertEquals(Integer.valueOf(3), state.getSeedVaultQuantity().get());
	}

	@Test(expected = IllegalArgumentException.class)
	public void rejectsNegativeSeedVaultQuantity()
	{
		ContractState.knownQuantity("Maple tree", 1, "Maple sapling", -1);
	}
}
