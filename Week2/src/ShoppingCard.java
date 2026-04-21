class ShoppingCart {
    private AbstractItem[] items;
    private int itemCount;

    public ShoppingCart(int capacity) {
        this.items = new AbstractItem[capacity];
        this.itemCount = 0;
    }

    public void addItem(AbstractItem item) {
        if (itemCount < items.length) {
            items[itemCount] = item;
            itemCount++;
            System.out.println("Đã thêm " + item.getName() + " vào giỏ hàng.");
        } else {
            System.out.println("Lỗi: Giỏ hàng đã đầy!");
        }
    }

    public void printInvoice() {
        double grandTotal = 0;
        System.out.println("\n--- CHI TIẾT HÓA ĐƠN ---");
        for (int i = 0; i < itemCount; i++) {
            AbstractItem item = items[i];
            double tax = item.calculateTax();
            double finalPrice = item.calculateFinalPrice();
            double shipping = (item instanceof PhysicalProduct) ? ((PhysicalProduct) item).calculateShippingFee() : 0;

            System.out.printf("Tên: %s | Giá gốc: %.0f | Thuế: %.0f | Ship: %.0f | Thành tiền: %.0f\n",
                    item.getName(), item.getBasePrice(), tax, shipping, finalPrice);

            grandTotal += finalPrice;
        }
        System.out.println("------------------------");
        System.out.printf("TỔNG CỘNG THANH TOÁN: %.0f VNĐ\n", grandTotal);
    }
}