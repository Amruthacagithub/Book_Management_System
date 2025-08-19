import java.util.*;

public class driver {
    public static void main(String[] args) {
        List<Books> books = DatasetReader.readBooksFromCSV("bestsellers with categories.csv");
        BookService service = new BookService(books);

        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\nChoose an option:");
            System.out.println("1. Count books by an author");
            System.out.println("2. List all authors");
            System.out.println("3. List all books by an author");
            System.out.println("4. Find books with a given rating");
            System.out.println("5. Show price of all books by an author");
            System.out.println("6. Exit");

            int choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1:
                    System.out.print("Enter author name: ");
                    String a1 = sc.nextLine();
                    System.out.println("Total books: " + service.countBooksByAuthor(a1));
                    break;
                case 2:
                    System.out.println("Authors: " + service.getAllAuthors());
                    break;
                case 3:
                    System.out.print("Enter author name: ");
                    String a2 = sc.nextLine();
                    System.out.println("Books: " + service.getBooksByAuthor(a2));
                    break;
                case 4:
                    System.out.print("Enter rating: ");
                    double r = sc.nextDouble();
                    List<Books> ratedBooks = service.getBooksByRating(r);
                    for (Books b : ratedBooks) {
                        b.printDetails();
                    }
                    break;
                case 5:
                    System.out.print("Enter author name: ");
                    String a3 = sc.nextLine();
                    Map<String, Integer> bookPrices = service.getBooksAndPricesByAuthor(a3);
                    for (String title : bookPrices.keySet()) {
                        System.out.println(title + " -> $" + bookPrices.get(title));
                    }
                    break;
                case 6:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }
        sc.close();
    }
}


// javac -cp ".:lib/*" *.java
// java -cp ".:lib/*" driver