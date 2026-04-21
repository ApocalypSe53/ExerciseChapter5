class DigitalService extends AbstractItem {
    private int licenseDurationMonths;

    public DigitalService(String sku, String name, double basePrice, int stockQuantity, int duration) {
        super(sku, name, basePrice, stockQuantity);
        this.licenseDurationMonths = duration;
    }

    @Override
    public double calculateTax() {
        return basePrice * 0.05;
    }

    @Override
    public double calculateFinalPrice() {
        return basePrice + calculateTax();
    }
}