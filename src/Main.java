public class Main {
    public static void main(String[] args) {
        Item[] cart = {
                new Book("Clean Code", 30),
                new Fruit("Apple", 2, 3.5),
                new Electronics("Smartphone", 700, 2),
                new Clothing("Jacket", 120, "L")
        };

        PriceCalculator priceVisitor = new PriceCalculator();
        DiscountVisitor discountVisitor = new DiscountVisitor();

        System.out.println("=== ITEM PRICES ===");
        for (Item item : cart) {
            item.accept(priceVisitor);
        }

        System.out.println("\n=== DISCOUNTS ===");
        for (Item item : cart) {
            item.accept(discountVisitor);
        }

        System.out.println("\nTotal Price: $" + priceVisitor.getTotal());
    }
}
