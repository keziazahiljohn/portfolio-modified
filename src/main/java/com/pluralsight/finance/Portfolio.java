package com.pluralsight.finance;

import java.util.List;

public class Portfolio {
    private String name;
    private String owner;
    private List<IValuable> assets;

    public Portfolio(String name, String owner, List<IValuable> assets) {
        this.name = name;
        this.owner = owner;
        this.assets = assets;
    }

    public void add(IValuable asset) {
        assets.add(asset);
    }

    public double getValue() {
        double totalValue = 0;
        for (IValuable valuable : assets) {
            totalValue += valuable.getValue();
        }
        return totalValue;
    }

    public IValuable getMostValuable() {
        if (assets.isEmpty()) {
            return null;
        }
        IValuable mostValuableAsset = assets.get(0);
        double highestValue = mostValuableAsset.getValue();

        for (IValuable asset : assets) {
            double assetValue = asset.getValue();
            if (assetValue > highestValue) {
                highestValue = assetValue;
                mostValuableAsset = asset;
            }
        }

        return mostValuableAsset;
    }

    public IValuable getLeastValuable() {
        if (assets.isEmpty()) {
            return null;
        }
        IValuable leastValuableAsset = assets.get(0);
        double lowestValue = leastValuableAsset.getValue();

        for (IValuable asset : assets) {
            double assetValue = asset.getValue();
            if (assetValue > lowestValue) {
                lowestValue = assetValue;
                leastValuableAsset = asset;
            }
        }

        return leastValuableAsset;
    }
}
