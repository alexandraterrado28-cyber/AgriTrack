public class Grain extends Crop {
    public Grain(String name) {
        super(name, 50.0, 2.0, 120); // 50 units/hectare, $2/unit, 120 days
    }

    @Override
    public double calculateYield(double area) {
        // Grains have a standard multiplier
        return baseYieldPerHectare * area;
    }
}
