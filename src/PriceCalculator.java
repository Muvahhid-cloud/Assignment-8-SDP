public class PriceCalculator implements Visitor {

    private double total = 0;

    @Override
    public void visit(Book book) {
        System.out.println("Book: " + book.getName() + " price $" + book.getPrice());
        total += book.getPrice();
    }

    @Override
    public void visit(Fruit fruit) {
        double price = fruit.getWeight() * fruit.getPricePerKg();
        System.out.println("Fruit: " + fruit.getName() + " price $" + price);
        total += price;
    }

    @Override
    public void visit(Electronics electronics) {
        System.out.println("Electronics: " + electronics.getName() +
                " price $" + electronics.getPrice() +
                " warranty " + electronics.getWarrantyYears() + " year(s)");
        total += electronics.getPrice();
    }

    @Override
    public void visit(Clothing clothing) {
        System.out.println("Clothing: " + clothing.getName() +
                " size " + clothing.getSize() +
                " price $" + clothing.getPrice());
        total += clothing.getPrice();
    }

    public double getTotal() {
        return total;
    }
}
