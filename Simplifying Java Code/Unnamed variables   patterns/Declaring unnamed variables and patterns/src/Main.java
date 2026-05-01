import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {

  public void main() {
    var dogs = List.of("Shiba Inu", "Poodle", "West Highland White Terrier", "Poodle");
    var dogCounts = new HashMap<String, AtomicInteger>();

    for (var dog : dogs) {
      dogCounts.computeIfAbsent(dog, k -> new AtomicInteger()).getAndIncrement();
    }

    IO.println("Dog counts: " + dogCounts);

    var books = List.of(new Book("A Study in Scarlet", "Arthur Conan Doyle"),
        new Book("Wuthering Heights", "Emily Brontë"),
        new Book("The Sign of the Four", "Arthur Conan Doyle"));

    var booksByDoyle = books.stream().filter(b -> switch (b) {
          case Book(String title, String author) when "Arthur Conan Doyle".equals(author) -> true;
          default -> false;
        })
        .toList();

    IO.println("Books by Arthur Conan Doyle: " + booksByDoyle);
  }

  record Book(String title, String author) {

  }
}