import com.opencsv.CSVReader;
import java.io.FileReader;
import java.util.*;
// import java.io.BufferedReader;

public class DatasetReader {

    public static List<Books> readBooksFromCSV(String fileName) {
        List<Books> books = new ArrayList<>();

        try (CSVReader reader = new CSVReader(new FileReader(fileName))) {
            String[] parts;
            reader.readNext();

            while ((parts = reader.readNext()) != null) {

                String title = parts[0];
                String author = parts[1];
                double userRating = Double.parseDouble(parts[2]);
                int reviews = Integer.parseInt(parts[3]);
                int price = Integer.parseInt(parts[4]);
                int year = Integer.parseInt(parts[5]);
                String genre = parts[6];
                
                books.add(new Books(title, author, userRating, reviews, price, year, genre));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return books;
    }
}

