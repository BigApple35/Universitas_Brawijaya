package PEMDAS.Tugas_OOP;

public class Item {
    String name;
    int quantity;
    int price;

    Item(String name, int quantity, int price) {
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    int getTotal() {
        return quantity * price;
    }
}
