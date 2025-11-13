class Item {
    String name;
    int amount;
    double price;

    Item(String name, int amount, double price) {
        this.name = name;
        this.amount = amount;
        this.price = price;
    }

    @Override
    public String toString() {
        return name + " | Amount: " + amount + " | Price: " + price;
    }
}