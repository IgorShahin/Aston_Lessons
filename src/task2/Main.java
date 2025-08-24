package task2;

import task2.collections.MyArrayList;
import task2.collections.MyHashSet;
import task2.model.Book;
import task2.model.Student;

import java.util.Collection;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        demoArrayList();
        demoHashSet();
        demoStudents();
    }

    private static void demoArrayList() {
        MyArrayList<String> fruits = new MyArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Cherry");
        fruits.addAll(java.util.List.of("Mango", "Orange"));

        System.out.println("Элемент по индексу 2: " + fruits.get(2));
        System.out.println("Удалили элемент с индексом 1: " + fruits.remove(1));
        System.out.print("Содержимое MyArrayList: ");
        for (int i = 0; i < fruits.size(); i++) {
            System.out.print(fruits.get(i) + " ");
        }
        System.out.println("\n");
    }

    private static void demoHashSet() {
        MyHashSet<String> cities = new MyHashSet<>();
        cities.add("Berlin");
        cities.add("Paris");
        cities.add("Berlin");
        cities.add("Tokyo");

        System.out.println("Удалили ли 'Paris'? " + cities.remove("Paris"));
        System.out.println("Удалили ли 'London'? " + cities.remove("London"));
        System.out.println();
    }

    private static void demoStudents() {
        List<Student> students = List.of(
                new Student("Ирина", List.of(
                        new Book("Война и мир", "Толстой", 1225, 1869),
                        new Book("Преступление и наказание", "Достоевский", 671, 1866),
                        new Book("Мастер и Маргарита", "Булгаков", 480, 1967),
                        new Book("Сто лет одиночества", "Г. Маркес", 417, 1967),
                        new Book("Над пропастью во ржи", "Сэлинджер", 277, 1951)
                )),
                new Student("Игорь", List.of(
                        new Book("1984", "Оруэлл", 328, 1949),
                        new Book("О дивный новый мир", "Хаксли", 311, 1932),
                        new Book("Три товарища", "Ремарк", 480, 1936),
                        new Book("Шантарам", "Робертс", 936, 2003),
                        new Book("Анна Каренина", "Толстой", 864, 1877)
                )),
                new Student("Анна", List.of(
                        new Book("Игры престолов", "Мартин", 835, 1996),
                        new Book("Гарри Поттер и философский камень", "Роулинг", 432, 1997),
                        new Book("Хоббит", "Толкин", 310, 1937),
                        new Book("Американские боги", "Нил Гейман", 635, 2001),
                        new Book("Metro 2033", "Глуховский", 460, 2005)
                ))
        );

        students.stream()
                .peek(System.out::println)
                .map(Student::books)
                .flatMap(Collection::stream)
                .sorted(Comparator.comparingInt(Book::pages))
                .distinct()
                .filter(b -> b.year() > 2000)
                .limit(3)
                .map(Book::year)
                .findFirst()
                .ifPresentOrElse(
                        y -> System.out.println("Год выпуска найденной книги: " + y),
                        () -> System.out.println("Подходящая книга не найдена")
                );
    }
}