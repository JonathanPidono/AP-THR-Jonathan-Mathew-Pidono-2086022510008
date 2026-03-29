package Question4;

public class question4 {
    public static void main(String[] args) {
        PhysicalMedia dvd      = new Dvd("Baby be Mine", 1982, 50000, 4);
        PhysicalMedia magazine = new Magazine("Nintendo Power #82", 1997, 25000, "Nintendo", 36);
        PhysicalMedia vinyl    = new Vinyl("Song of The Wind", 1967, 350000, 12);

        dvd.getDescription();
        System.out.println();
        magazine.getDescription();
        System.out.println();
        vinyl.getDescription();
    }
}

class PhysicalMedia {
    private String title;
    private int releaseYear;
    private double price;

    public PhysicalMedia(String title, int releaseYear, double price) {
        if (title.length() >= 255)
            throw new IllegalArgumentException("Title must be under 255 characters");
        if (releaseYear <= 1800 || releaseYear >= 2026)
            throw new IllegalArgumentException("Release year must be between 1800 and 2026");

        this.title       = title;
        this.releaseYear = releaseYear;
        this.price       = price;
    }

    public void getDescription() {
        System.out.println("Title: " + title);
        System.out.println("releaseYear: " + releaseYear);
        System.out.println("Price: " + (int) price);
    }

    public String getTitle()     { return title; }
    public int getReleaseYear()  { return releaseYear; }
    public double getPrice()     { return price; }
}

class Dvd extends PhysicalMedia {
    private double runtime;

    public Dvd(String title, int releaseYear, double price, double runtime) {
        super(title, releaseYear, price);
        if (runtime >= 720)
            throw new IllegalArgumentException("Runtime must be less than 720 minutes");
        this.runtime = runtime;
    }

    @Override
    public void getDescription() {
        super.getDescription();
        System.out.println("Runtime: " + (int) runtime + " minutes");
    }
}

class Magazine extends PhysicalMedia {
    private String author;
    private int numPages;

    public Magazine(String title, int releaseYear, double price, String author, int numPages) {
        super(title, releaseYear, price);
        if (author.length() >= 50)
            throw new IllegalArgumentException("Author must be under 50 characters");
        this.author   = author;
        this.numPages = numPages;
    }

    @Override
    public void getDescription() {
        super.getDescription();
        System.out.println("Author: " + author);
        System.out.println("Number of Pages: " + numPages);
    }
}

class Vinyl extends PhysicalMedia {
    private int size;

    public Vinyl(String title, int releaseYear, double price, int size) {
        super(title, releaseYear, price);
        if (size > 12)
            throw new IllegalArgumentException("Size must be 12 inches or less");
        this.size = size;
    }

    @Override
    public void getDescription() {
        super.getDescription();
        System.out.println("Size in inches: " + size);
    }
}