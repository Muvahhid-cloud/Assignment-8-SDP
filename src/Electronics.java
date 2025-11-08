public class Electronics implements Item {
    private String name;
    private double price;
    private int warrantyYears;

    public Electronics(String name, double price, int warrantyYears) {
        this.name = name;
        this.price = price;
        this.warrantyYears = warrantyYears;
    }

    public double getPrice() {
        return price;
    }

    public int getWarrantyYears() {
        return warrantyYears;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
