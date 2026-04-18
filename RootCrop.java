public class RootCrop extends Crop {
    public RootCrop(String name) {
        super(name, 20.0, 5.0, 90); // 20 units/hectare, $5/unit, 90 days
    }

    @Override
    public double calculateYield(double area) {
        // Root crops have a 1.2x multiplier due to soil enrichment practices
        return (baseYieldPerHectare * area) * 1.2;
    }
}