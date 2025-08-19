public class Books {
    private String title;
    private String author;
    private double userRating;
    private int reviews;
    private int price;
    private String genre;
    private int year;

    public Books(String title, String author, double userRating, int reviews, int price, int year, String genre){
        this.title = title;
        this.author = author;
        this.userRating = userRating;
        this.reviews = reviews;
        this.price = price;
        this.genre = genre;
        this.year = year;
    }

    public String getAuthor(){ return author; }
    public String getTitle(){ return title; }
    public double getUserRating(){ return userRating; }
    public int getPrice(){ return price; }
    public int getYear(){ return year; }
    public String getGenre(){ return genre; }

    public void printDetails(){
        System.out.println(title + " by " + author + " ( " + year + " ) [ " + genre + " ]");
    }
}
