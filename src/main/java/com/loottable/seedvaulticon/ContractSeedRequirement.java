package com.loottable.seedvaulticon;

public class ContractSeedRequirement
{
    private final int contractType;
    private final String cropName;
    private final int seedItemId;
    private final String seedName;

    public ContractSeedRequirement(
        int contractType, String cropName, int seedItemId, String seedName
    ){
        this.contractType = contractType;
        this.cropName = cropName;
        this.seedItemId = seedItemId;
        this.seedName = seedName;
    }

    public int getContractType()
    {
        return contractType;
    }

    public String getCropName()
    {
        return cropName;
    }

    public int getSeedItemId()
    {
        return seedItemId;
    }

    public String getSeedName()
    {
        return seedName;
    }
}
