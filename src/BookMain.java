import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class BookMain {
    public static void main(String[] args) {

        List<Book> books = Arrays.asList(
                new Book("Harry Potter", "J.K. Rowling", "Fantasy", 1997, 4.9),
                new Book("The Hobbit", "J.R.R. Tolkien", "Fantasy", 1937, 4.8),
                new Book("Java Programming", "John Doe", "Education", 2015, 4.2),
                new Book("Clean Code", "Robert Martin", "Education", 2008, 4.7),
                new Book("The Da Vinci Code", "Dan Brown", "Thriller", 2003, 4.1),
                new Book("Angels & Demons", "Dan Brown", "Thriller", 2000, 4.0)
        );

        List<Book> fantasyBooks = books.stream()
                .filter(b -> b.getGenre().equals("Fantasy"))
                .collect(Collectors.toList());

        fantasyBooks.forEach(b -> System.out.println(b.getTitle()));

        List<String> recentBookTitles = books.stream()
                .filter(b -> b.getPublishYear() > 2000)
                .map(Book::getTitle)
                .collect(Collectors.toList());

        recentBookTitles.forEach(System.out::println);


        List<Book> sortedBooks = books.stream()
                .sorted(Comparator.comparingInt(Book::getPublishYear))
                .collect(Collectors.toList());

        sortedBooks.forEach(b -> System.out.println(b.getPublishYear() + " - " + b.getTitle()));


        Map<String, List<Book>> booksByGenre = books.stream()
                .collect(Collectors.groupingBy(Book::getGenre));

        booksByGenre.forEach((genre, list) -> {
            System.out.println(genre + ":");
            list.forEach(b -> System.out.println("  " + b.getTitle()));
        });



    }
}
