// model/Product.java
package model;

public class Product {
    private String name;
    private String category;
    private int price; // Цена в копейках

    public Product(String name, String category, int price) {
        this.name = name;
        this.category = category;
        this.price = price;
    }

    // Геттеры
    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public int getPrice() {
        return price;
    }

    // Форматирование цены в рубли и копейки
    public String getFormattedPrice() {
        int rubles = price / 100;
        int kopecks = price % 100;
        return String.format("%d.%02d", rubles, kopecks);
    }

    @Override
    public String toString() {
        return "Product{name='" + name + "', category='" + category + "', price=" + getFormattedPrice() + "}";
    }
}