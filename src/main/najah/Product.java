package main.najah;

public class Product {
    String name;
    int price;

    public Product(String name, int price) {
        if(price < 0) {
            throw new IllegalArgumentException();
        }
        this.name = name;
        this.price = price;
    }

    public int getPrice() {
        return price;
    }
}