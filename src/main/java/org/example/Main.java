package org.example;

import org.example.C.Book;
import org.example.C.Library;

public class Main {
    public static void main(String[] args) {
        Library lib = new Library();

        lib.add(new Book("1", "Книга 1", "Автор 1", 2000, 100));
        lib.add(new Book("2", "Книга 2", "Автор 1", 2010, 200));
        lib.add(new Book("3", "Книга 3", "Автор 1", 2005, 150));
        lib.add(new Book("4", "Книга 4", "Автор 2", 1999, 300));
        lib.add(new Book("5", "Книга 5", "Автор 2", 2020, 250));
        lib.add(new Book("6", "Книга 6", "Автор 3", 2015, 400));

        System.out.println("Все книги:");
        lib.getAll().forEach(System.out::println);

        System.out.println("\nПоиск ISBN 3: " + lib.findByIsbn("3").orElse(null));
        System.out.println("Поиск ISBN 99: " + lib.findByIsbn("99").orElse(null));

        System.out.println("\nremove(5): " + lib.remove("5"));
        System.out.println("remove(5): " + lib.remove("5"));

        System.out.println("\nКниги Автора 1 по году: " + lib.titlesByAuthor("Автор 1"));

        System.out.println("\nГруппировка:");
        lib.groupByAuthor().forEach((a, l) -> System.out.println(a + " -> " + l));

        var copy = lib.getAll();
        copy.clear();
        System.out.println("\nРазмер после очистки копии: " + lib.getAll().size());

        try {
            new Book("", "Книга X", "Автор X", 2000, 100);
        } catch (IllegalArgumentException e) {
            System.out.println("\nОшибка конструктора: " + e.getMessage());
        }

        try {
            lib.add(new Book("1", "Дубликат", "Автор X", 2000, 100));
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка добавления: " + e.getMessage());
        }
    }
}
