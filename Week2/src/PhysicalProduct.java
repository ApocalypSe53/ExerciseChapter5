class PhysicalProduct extends AbstractItem {
    private double weightInKg;
    private static final double SHIPPING_RATE = 20000;

    public PhysicalProduct(String sku, String name, double basePrice, int stockQuantity, double weightInKg) {
        super(sku, name, basePrice, stockQuantity);
        this.weightInKg = weightInKg;
    }

    @Override
    public double calculateTax() {
        return basePrice * 0.10;
    }

    public double calculateShippingFee() {
        return weightInKg * SHIPPING_RATE;
    }

    @Override
    public double calculateFinalPrice() {
        return basePrice + calculateTax() + calculateShippingFee();
    }
}