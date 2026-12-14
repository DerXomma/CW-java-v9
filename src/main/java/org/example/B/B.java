package org.example.B;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class B {
    public void main(String[] args) {}
}

class Product {
    private final String name;
    private final long priceKopecks;

    Product(String name, long priceKopecks) {
        this.name = name;
        this.priceKopecks = priceKopecks;
    }

    String getName() { return name; }
    long getPriceKopecks() { return priceKopecks; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Product)) return false;
        Product p = (Product) o;
        return priceKopecks == p.priceKopecks && name.equals(p.name);
    }

    // Исправлено: обязательно нужен hashCode, так как есть HashMap
    @Override
    public int hashCode() {
        return Objects.hash(name, priceKopecks);
    }
}

class Cart {
    // товар -> количество
    private final Map<Product, Integer> items = new HashMap<>();

    // Добавляет товар. Повторное добавление того же товара увеличивает количество.
    void add(Product p, int qty) {
        if (qty <= 0) {
            throw new IllegalArgumentException("Количество должно быть положительным");
        }
        items.merge(p, qty, Integer::sum); // Исправлено: суммирует со старым значением, а не стирает
    }

    // Количество товара в корзине; 0, если товара нет
    int quantityOf(Product p) {
        return items.getOrDefault(p, 0); // Исправлено: при отсутствии ключа вернёт 0, а не null (при .get())
    }

    // Число разных товаров в корзине
    int positions() {
        return items.size();
    }
}
