public class DiscountVisitor implements Visitor {

    @Override
    public void visit(Book book) {
        double discount = book.getPrice() * 0.1;
        System.out.println(book.getName() + " book discount: $" + discount);
    }

    @Override
    public void visit(Fruit fruit) {
        double discount = fruit.getWeight() * fruit.getPricePerKg() * 0.05;
        System.out.println(fruit.getName() + " fruit discount: $" + discount);
    }

    @Override
    public void visit(Electronics electronics) {
        double discount = electronics.getPrice() * 0.15;
        System.out.println(electronics.getName() + " electronics discount: $" + discount);
    }

    @Override
    public void visit(Clothing clothing) {
        double discount = clothing.getPrice() * 0.2;
        System.out.println(clothing.getName() + " clothing discount: $" + discount);
    }
}
