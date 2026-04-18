public abstract class Crop {
    protected String name;
    protected double baseYieldPerHectare;
    protected double marketPricePerUnit;
    protected int daysToHarvest;

    public Crop(String name, double baseYield, double marketPrice, int daysToHarvest) {
        this.name = name;
        this.baseYieldPerHectare = baseYield;
        this.marketPricePerUnit = marketPrice;
        this.daysToHarvest = daysToHarvest;
    }

    // Polymorphic method
    public abstract double calculateYield(double area);

    public double calculateRevenue(double yield) {
        return yield * marketPricePerUnit;
    }

    public int getDaysToHarvest() {
        return daysToHarvest;
    }
}