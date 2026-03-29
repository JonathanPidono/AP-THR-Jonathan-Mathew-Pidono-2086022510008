package Question5;

import java.util.Scanner;
import java.util.Stack;

public class question5 {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        do {
            System.out.println("\nLIBRARY OF ALEXANDRIA Restoration");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Delete Book");
            System.out.println("4. Exit");
            System.out.print("Choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1: library.addBook();    break;
                case 2: library.viewBooks();  break;
                case 3: library.deleteBook(); break;
                case 4: System.out.println("Goodbye!"); break;
                default: System.out.println("Invalid choice!"); break;
            }
        } while (choice != 4);

        scanner.close();
    }

    static class Book {
        protected String title;
        protected String author;
        protected int year;

        public Book(String title, String author, int year) {
            this.title  = title.length()  >= 255 ? "" : title;
            this.author = author.length() >= 50  ? "" : author; 
            this.year   = (year <= 1800 || year >= 2026) ? 0 : year;
        }

        public String getInfo() {
            return "Title: " + title + "\nAuthor: " + author + "\nYear of Publication: " + year;
        }
    }

    static class GeneralBook extends Book {
        private String genre;

        public GeneralBook(String title, String author, int year, String genre) {
            super(title, author, year);
            this.genre = genre.length() >= 30 ? "" : genre;
        }

        @Override
        public String getInfo() { return super.getInfo() + "\nGenre: " + genre; }
    }

    static class ChildrenBook extends Book {
        private int minAge;
        private boolean hasVisualisation;

        public ChildrenBook(String title, String author, int year, int minAge, boolean hasVisualisation) {
            super(title, author, year);
            this.minAge           = (minAge <= 3 || minAge >= 12) ? 0 : minAge;
            this.hasVisualisation = hasVisualisation;
        }

        @Override
        public String getInfo() {
            return super.getInfo() + "\nMinimum Age: " + minAge +
                   "\nHas Visualisation: " + (hasVisualisation ? "Yes" : "No");
        }
    }

    static class Library {
        private Stack<Book> books;
        private Scanner sc;

        public Library() {
            books = new Stack<>();
            sc    = new Scanner(System.in);

            books.push(new Book("Why Black Moves First", "Wesley So", 2025));
            books.push(new GeneralBook("Inside Black Mesa", "Dr. Isaac Kleiner", 1997, "Documentary"));
            books.push(new ChildrenBook("Got Science?", "Rachel Dawes", 2015, 5, true));
            books.push(new GeneralBook("The Art of War", "Sun Tzu", 1910, "Philosophy"));
            books.push(new ChildrenBook("The Little Prince", "Antoine de Saint", 1943, 6, true));
        }

        public void addBook() {
            System.out.println("\nBook Type:\n1. Book\n2. General Book\n3. Children Book");
            System.out.print("Choice: ");
            int type = sc.nextInt();
            sc.nextLine();

            System.out.print("Title: ");  String title  = sc.nextLine();
            System.out.print("Author: "); String author = sc.nextLine();
            System.out.print("Year: ");   int year      = sc.nextInt(); sc.nextLine();

            switch (type) {
                case 1:
                    books.push(new Book(title, author, year));
                    break;
                case 2:
                    System.out.print("Genre: ");
                    books.push(new GeneralBook(title, author, year, sc.nextLine()));
                    break;
                case 3:
                    System.out.print("Minimum Age: ");       int minAge = sc.nextInt(); sc.nextLine();
                    System.out.print("Has Visualisation: "); boolean hasVis = sc.nextBoolean(); sc.nextLine();
                    books.push(new ChildrenBook(title, author, year, minAge, hasVis));
                    break;
                default:
                    System.out.println("Invalid type!"); return;
            }
            System.out.println("Book added!");
        }

        public void viewBooks() {
            if (books.isEmpty()) { System.out.println("No books in library."); return; }
            Stack<Book> temp = new Stack<>();
            while (!books.isEmpty()) temp.push(books.pop());
            System.out.println("\nBOOK LIST");
            while (!temp.isEmpty()) {
                Book b = temp.pop();
                books.push(b);
                System.out.println(b.getInfo() + "\n");
            }
        }

        public void deleteBook() {
            if (books.isEmpty()) { System.out.println("No books to delete."); return; }
            System.out.print("Enter title to delete: ");
            String title = sc.nextLine();
            Stack<Book> temp = new Stack<>();
            boolean found = false;
            while (!books.isEmpty()) {
                Book b = books.pop();
                if (!found && b.title.equals(title)) { found = true; System.out.println("Deleted: " + b.title); }
                else temp.push(b);
            }
            while (!temp.isEmpty()) books.push(temp.pop());
            if (!found) System.out.println("Book not found: " + title);
        }
    }
}