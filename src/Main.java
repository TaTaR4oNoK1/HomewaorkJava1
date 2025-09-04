import java.util.Comparator;
import java.util.List; 
import java.util.Optional;

class Book {
    private final String title;
    private final int pages;
    private final int year;

    public Book(String title, int pages, int year) {
        this.title = title;
        this.pages = pages;
        this.year = year;
    }

    public String getTitle() {
        return title;
    }

    public int getPages() {
        return pages;
    }

    public int getYear() {
        return year;
    }

    @Override
    public String toString() {
        return "Название: " + title + ", " + pages + "с., " + year + "г.";
    }
}

class Student {
    private final String name;
    private final List<Book> books;

    public Student(String name, List<Book> books) {
        this.name = name;
        this.books = books;
    }

    public List<Book> getBooks() {
        return books;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Студент: " + name + ";"; // Можно вывести книги студентов, добавив здесь books
    }
}

public class Main {
    public static void main(String[] args) {
        MyArrayList<Student> students = new MyArrayList<>();

        MyArrayList<Book> booksMikhail = new MyArrayList<>();
        booksMikhail.add(new Book("Книга 11", 100, 1999));
        booksMikhail.add(new Book("Книга 21", 150, 2005));
        booksMikhail.add(new Book("Книга 31", 120, 2010));        
        booksMikhail.add(new Book("Книга 41", 110, 1905));
        booksMikhail.add(new Book("Книга 51", 180, 2000));

        Student mikhail = new Student("Михаил", booksMikhail.getList());

        MyArrayList<Book> booksSergey = new MyArrayList<>();
        booksSergey.add(new Book("Книга 12", 130, 2002));
        booksSergey.add(new Book("Книга 22", 140, 2018));
        booksSergey.add(new Book("Книга 32", 110, 2020));        
        booksSergey.add(new Book("Книга 42", 120, 1997));
        booksSergey.add(new Book("Книга 52", 140, 1999));

        Student sergey = new Student("Сергей", booksSergey.getList());
        students.add(mikhail);
        students.add(sergey);

        Optional<Integer> result = students.getList().stream()
                .peek(System.out::println) // вывожу имена студентов, так как не понял, нужны ли и их книги
                .flatMap(student -> student.getBooks().stream())
                .sorted(Comparator.comparingInt(Book::getPages))
                .distinct()
                .filter(book -> book.getYear() > 2000)
                .peek(book -> System.out.println("Название книги: " + book.getTitle()))
                .limit(3)
                .map(Book::getYear)
                .findFirst();
        result.ifPresentOrElse(
            year -> System.out.println("Год выпуска найденной книги: " + year),
            () -> System.out.println("Книга не найдена")
        );
    }
}