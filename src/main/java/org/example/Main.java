package org.example;


import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.io.File;
import java.io.IOException;
import java.util.*;

public class Main {
    private static final Integer MODE_1 = 1;
    private static final Integer MODE_2 = 2;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //Library library = new Library();
        ArrayList<Book> listOfBooks = new ArrayList<>();
        listOfBooks.add(Book.builder()
                .title("The Hunger Games")
                .author("Suzanne Collins")
                .genre("Dystopia")
                .year("2008")
               .build());
        listOfBooks.add(Book.builder()
                .title("Catching Fire")
                .author("Suzanne Collins")
                .genre("Dystopia")
                .year("2009")
                .build());
        listOfBooks.add(Book.builder()
                .title("Mockingjay")
                .author("Suzanne Collins")
                .genre("Dystopia")
                .year("2010")
                .build());
        listOfBooks.add(Book.builder()
                .title("The Ballad of Songbirds and Snakes")
                .author("Suzanne Collins")
                .genre("Dystopia")
                .year("2020")
                .build());
        listOfBooks.add(Book.builder()
                .title("Sunrise on the Reaping")
                .author("Suzanne Collins")
                .genre("Dystopia")
                .year("2025")
                .build());
        Integer choice = 1;
        while(choice != 8){
            choice = EnterInstructions(scanner);
            switch(choice){
                case 1:

                    ShowListOfBooks(scanner, listOfBooks);
                    if (scanner.hasNextLine()) {
                        scanner.nextLine();
                    }
                    break;
                case 2:
                    listOfBooks.add(CreateBook(scanner, MODE_1));
                    break;
                case 3:
                    ShowListOfBooks(scanner, FindBooksByKeyword(listOfBooks,GetKeyword(scanner)));
                    break;
                case 4:
                    ShowListOfBooks(scanner, FindBooksByArguments(listOfBooks, CreateBook(scanner, MODE_2)));
                    break;
                case 5:
                    scanner.nextLine();
                    System.out.print("Enter the name of the file for example: books.json: ");
                    String filename = scanner.nextLine();
                    if (!filename.endsWith(".json")) {
                        filename += ".json";
                    }
                    saveToJsonFile(listOfBooks, filename);
                    break;
                case 6:
                    scanner.nextLine();
                    System.out.println("Please enter the path to the JSON file:");
                    System.out.println("You can either write the name of the file which is located in data directory like books.json or the full path to your JSON file:");
                    String filePath = scanner.nextLine();
                    listOfBooks = loadFromJsonFile(filePath, listOfBooks);
                    break;
                case 7:
                    Book bookToEdit = selectBookToEdit(scanner, listOfBooks);
                    if (bookToEdit != null) {
                        editBook(scanner, bookToEdit);
                    }
                    break;
            }
        }
        scanner.close();
    }

    public static Book CreateBook(Scanner scanner, Integer mode){
        scanner.nextLine();
        String title = "";
        if(mode.equals(MODE_1)) {
            do {
                System.out.println("Enter the title of the book:");
                title = scanner.nextLine();
            } while (title == null || title.length() < 1);
        }
        if(mode.equals(MODE_2)){
            System.out.println("Enter the title of the book:");
            title = scanner.nextLine();
        }
        System.out.println("Enter the author of the book:");
        String author = scanner.nextLine();
        System.out.println("Enter the genre of the book:");
        String genre = scanner.nextLine();
        System.out.println("Enter the year when the book was published:");
        String year = scanner.nextLine();
        if(mode.equals(MODE_1)){
            return Book.builder().
                    title(title).
                    author(getOrDefault(author, "Unknown author"))
                    .genre(getOrDefault(genre, "Unknown genre"))
                    .year(getOrDefault(year, "Unknown year"))
                    .build();
        }
        if(mode.equals(MODE_2)) {
            return Book.builder()
                    .title(title.isEmpty() ? null : title)
                    .author(author.isEmpty() ? null : author)
                    .genre(genre.isEmpty() ? null : genre)
                    .year(year.isEmpty() ? null : year)
                    .build();
        }
        return Book.builder().title("Default").build();
    }

    private static String getOrDefault(String attribute, String defaultAttribute) {
        return (attribute == null || attribute.isEmpty()) ? defaultAttribute : attribute;
    }

    public static Integer EnterInstructions(Scanner scanner){

        System.out.println("📖Welcome to my library📖");
        System.out.println("Here are your options:");
        System.out.println("1. Show books in my library\n" +
                "2. Add a new book\n" +
                "3. Find a book with a keyword\n" +
                "4. Find a book by its arguments\n" +
                "5. Save a list of books to the file\n" +
                "6. Upload a list of books from the file\n" +
                "7. Edit a book\n" +
                "8. Exit library");

        Integer choice = null;
        while (choice == null) {
            System.out.print("Enter a number from 1 to 8: ");

            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();

                if (choice < 1 || choice > 8) {
                    System.out.println("You should enter a number from 1 to 8!");
                    choice = null;
                }
            } else {
                System.out.println("Please enter a number, not a random symbol!");
                scanner.next();
            }
        }
        return choice;
    }

    public static void ShowListOfBooks(Scanner scanner, ArrayList<Book> listOfBooks){
        System.out.println("The best library");
        if(listOfBooks.isEmpty()){
            System.out.println("Not found");
        }
        for(Book book : listOfBooks){
            System.out.print("Title: " + book.getTitle());
            System.out.print("  Author: " + book.getAuthor());
            System.out.print("  Genre: " + book.getGenre());
            System.out.print("  Year: " + book.getYear() + "\n");

        }
        System.out.print("Press Enter to continue...");
        if (scanner.hasNextLine()) {
            scanner.nextLine();
        }


    }

    public static String GetKeyword(Scanner scanner){
        scanner.nextLine();
        String keyword = null;
        do {
            System.out.println("Enter the keyword: ");
            keyword = scanner.nextLine();
        }while(keyword == null || keyword.length()<1);
        return keyword;
    }

    public static ArrayList<Book> FindBooksByKeyword(ArrayList<Book> listOfBooks, String keyword){
        ArrayList<Book> result = new ArrayList<>();
        for(Book book : listOfBooks){
            if(book.getTitle().contains(keyword)
                    || book.getYear().contains(keyword)
                    || book.getAuthor().contains(keyword)
                    || book.getGenre().contains(keyword)){
                result.add(book);
            }
        }
        return result;

    }

    public static ArrayList<Book> FindBooksByArguments(ArrayList<Book> listOfBooks, Book criteria){
        ArrayList<Book> result = new ArrayList<>();
        for(Book book : listOfBooks){
            Boolean isTitle = false;
            if(criteria.getTitle() != null && !criteria.getTitle().isEmpty()) {
                if(book.getTitle() != null && book.getTitle().contains(criteria.getTitle())){
                    isTitle = true;
                } else {
                    isTitle = false;
                }
            } else  {
                isTitle = true;
            }
            Boolean isGenre = false;
            if(criteria.getGenre() != null && !criteria.getGenre().isEmpty()) {
                if(book.getGenre() != null && book.getGenre().contains(criteria.getGenre())){
                    isGenre = true;
                } else {
                    isGenre = false;
                }
            } else  {
                isGenre = true;
            }
            Boolean isAuthor = false;
            if(criteria.getAuthor() != null && !criteria.getAuthor().isEmpty()) {
                if(book.getAuthor() != null && book.getAuthor().contains(criteria.getAuthor())){
                    isAuthor = true;
                } else {
                    isAuthor = false;
                }
            } else  {
                isAuthor = true;
            }
            Boolean isYear = false;
            if(criteria.getYear() != null && !criteria.getYear().isEmpty()) {
                if(book.getYear() != null && book.getYear().contains(criteria.getYear())){
                    isYear = true;
                } else {
                    isYear = false;
                }
            } else  {
                isYear = true;
            }
            if(isYear&&isTitle&&isGenre&&isAuthor){
                result.add(book);
            }
        }
        return result;
    }

    public static void saveToJsonFile(ArrayList<Book> books, String filename) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
            File dataDir = new File("data");
            if (!dataDir.exists()) {
                dataDir.mkdirs();
            }
            File file = new File(dataDir, filename);
            if (!dataDir.canWrite()) {
                System.out.println("No permission to write in directory: " + dataDir.getAbsolutePath());
                return;
            }
            if (file.exists() && !file.canWrite()) {
                System.out.println("No permission to overwrite file: " + file.getAbsolutePath());
                return;
            }
            objectMapper.writeValue(file, books);
            System.out.println("The list of books is uploaded in : " + file.getAbsolutePath());

        } catch (IOException e) {
            System.out.println("❌ Sorry we could not save a list of books in the file: " + e.getMessage());
            if (e.getMessage().contains("Permission denied")) {
                System.out.println("Please check file permissions");
            } else if (e.getMessage().contains("No space")) {
                System.out.println("Disk is full. Please free up space");
            } else if (e.getMessage().contains("Access is denied")) {
                System.out.println("File might be opened in another program");
            }
        }
    }

    public static ArrayList<Book> loadFromJsonFile(String filePath, ArrayList<Book> currentBooks) {
        try {
            if (!filePath.toLowerCase().endsWith(".json")) {
                System.out.println("The file must be in JSON format");
                System.out.println("Your file: " + filePath);
                return currentBooks;
            }
            ObjectMapper objectMapper = new ObjectMapper();
            File file = new File(filePath);
            if (!file.exists() && !filePath.contains(File.separator)) {
                file = new File("data", filePath);
            }
            if (!file.exists()) {
                System.out.println("Sorry, we couldn't locate the file: " + file.getAbsolutePath());
                return currentBooks;
            }
            if (file.length() == 0) {
                System.out.println("Sorry, the file is empty: " + filePath);
                return currentBooks;
            }
            ArrayList<Book> loadedBooks = objectMapper.readValue(
                    file,
                    new TypeReference<ArrayList<Book>>() {}
            );
            ArrayList<Book> updatedBooks = updatedBookLists(currentBooks, loadedBooks);
            System.out.println("The list of books is updated");
            System.out.println("Total number of books: " + updatedBooks.size());
            return updatedBooks;
        } catch (IOException e) {
            System.out.println("Sorry, the books from the file were not uploaded: " + e.getMessage());
            return currentBooks;
        }
    }

    private static ArrayList<Book> updatedBookLists(ArrayList<Book> list1, ArrayList<Book> list2) {
        ArrayList<Book> result = new ArrayList<>(list1);
        for (Book newBook : list2) {
            if (!containsBook(result, newBook)) {
                result.add(newBook);
            }
        }
        return result;
    }

    private static boolean containsBook(ArrayList<Book> books, Book bookWeNeed) {
        for (Book book : books) {
            if (areEqual(book, bookWeNeed)) {
                return true;
            }
        }
        return false;
    }

    private static boolean areEqual(Book book1, Book book2) {
        return Objects.equals(book1.getTitle(), book2.getTitle()) &&
                Objects.equals(book1.getAuthor(), book2.getAuthor()) &&
                Objects.equals(book1.getGenre(), book2.getGenre()) &&
                Objects.equals(book1.getYear(), book2.getYear());
    }

    public static Book selectBookToEdit(Scanner scanner, ArrayList<Book> books) {
        if (books.isEmpty()) {
            System.out.println("No books in library to edit");
            return null;
        }
        System.out.println("\n Select a book to edit:");
        for (int i = 0; i < books.size(); i++) {
            Book book = books.get(i);
            System.out.printf("%d. %s by %s (%s)%n",
                    i + 1, book.getTitle(), book.getAuthor(), book.getYear());
        }

        System.out.print("Enter book number (or 0 to cancel): ");

        try {
            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 0) {
                System.out.println("Edit cancelled");
                return null;
            }

            if (choice < 1 || choice > books.size()) {
                System.out.println("Invalid book number");
                return null;
            }

            return books.get(choice - 1);

        } catch (Exception e) {
            System.out.println("❌ Please enter a valid number");
            scanner.nextLine();
            return null;
        }
    }

    public static void editBook(Scanner scanner, Book book) {
        if (book == null) return;
        System.out.println("\nEditing book: " + book.getTitle());
        System.out.println("Leave field empty to keep the current value");
        System.out.print("Title [" + book.getTitle() + "]: ");
        String newTitle = scanner.nextLine();
        if (!newTitle.trim().isEmpty()) {
            book.setTitle(newTitle);
        }
        System.out.print("Author [" + book.getAuthor() + "]: ");
        String newAuthor = scanner.nextLine();
        if (!newAuthor.trim().isEmpty()) {
            book.setAuthor(newAuthor);
        }
        System.out.print("Genre [" + book.getGenre() + "]: ");
        String newGenre = scanner.nextLine();
        if (!newGenre.trim().isEmpty()) {
            book.setGenre(newGenre);
        }
        System.out.print("Year [" + book.getYear() + "]: ");
        String newYear = scanner.nextLine();
        if (!newYear.trim().isEmpty()) {
            book.setYear(newYear);
        }
        System.out.println("Book updated successfully!");
    }

}