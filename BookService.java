import java.util.*;

public class BookService {
    private List<Books> books;

    public BookService(List<Books> books) {
        this.books = books;
    }

    // 1. Count books by an author
    public int countBooksByAuthor(String authorName) {
        int count = 0;
        for (Books b : books) {
            if (b.getAuthor().equalsIgnoreCase(authorName)) {
                count++;
            }
        }
        return count;
    }

    // 2. All authors
    public Set<String> getAllAuthors() {
        Set<String> authors = new HashSet<>();
        for (Books b : books) {
            authors.add(b.getAuthor());
        }
        return authors;
    }

    // 3. All books by an author
    public List<String> getBooksByAuthor(String authorName) {
        List<String> titles = new ArrayList<>();
        for (Books b : books) {
            if (b.getAuthor().equalsIgnoreCase(authorName)) {
                titles.add(b.getTitle());
            }
        }
        return titles;
    }

    // 4. Classify by rating
    public List<Books> getBooksByRating(double rating) {
        List<Books> result = new ArrayList<>();
        for (Books b : books) {
            if (b.getUserRating() == rating) {
                result.add(b);
            }
        }
        return result;
    }

    // 5. Books + Prices by author
    public Map<String, Integer> getBooksAndPricesByAuthor(String authorName) {
        Map<String, Integer> result = new LinkedHashMap<>();
        for (Books b : books) {
            if (b.getAuthor().equalsIgnoreCase(authorName)) {
                result.put(b.getTitle(), b.getPrice());
            }
        }
        return result;
    }
}
