package com.loottable.seedvaulticon;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class ContractSeedRequirementTest
{
    @Test
    public void storesAndReturnsConstructorValues()
{
    ContractSeedRequirement requirement =
        new ContractSeedRequirement(1, "Ranarr", 5295, "Ranarr seed");

    assertEquals(1, requirement.getContractType());
    assertEquals("Ranarr", requirement.getCropName());
    assertEquals(5295, requirement.getSeedItemId());
    assertEquals("Ranarr seed", requirement.getSeedName());
}
}
