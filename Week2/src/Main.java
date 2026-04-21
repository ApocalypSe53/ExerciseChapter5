public class Main {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart(50);

        PhysicalProduct laptop = new PhysicalProduct("PROD01", "Laptop XPS 15", 20000000, 10, 2.5);
        DigitalService antivirus = new DigitalService("SERV01", "Kaspersky Anti-Virus", 500000, 999, 12);

        if (laptop.reduceStock(1)) {
            cart.addItem(laptop);
        } else {
            System.out.println("Lỗi: Laptop hết hàng!");
        }

        if (antivirus.reduceStock(1)) {
            cart.addItem(antivirus);
        }

        cart.printInvoice();

        System.out.println("\n--- ĐỐI SOÁT TỒN KHO ---");
        System.out.println("Laptop còn lại: " + laptop.getStockQuantity());
        System.out.println("Antivirus còn lại: " + antivirus.getStockQuantity());
    }
}