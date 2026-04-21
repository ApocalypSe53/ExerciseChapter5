abstract class AbstractItem implements iTaxable {
    private String sku;
    private String name;
    protected double basePrice;
    private int stockQuantity;

    public AbstractItem(String sku, String name, double basePrice, int stockQuantity) {
        if (stockQuantity < 0) {
            throw new IllegalArgumentException("Tồn kho không hợp lệ");
        }
        this.sku = sku;
        this.name = name;
        this.basePrice = basePrice;
        this.stockQuantity = stockQuantity;
    }

    public boolean reduceStock(int amount) {
        if (amount > 0 && this.stockQuantity >= amount) {
            this.stockQuantity -= amount;
            return true;
        }
        return false;
    }

    public abstract double calculateFinalPrice();

    public String getName() { return name; }
    public double getBasePrice() { return basePrice; }
    public int getStockQuantity() { return stockQuantity; }
}