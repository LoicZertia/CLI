package services;

import classes.Book;
import classes.User;
import storage.Csv;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

public class BookCsvStore {

    private static Map<Integer, Book> bookMap = new HashMap<>();

    public static void loadAll() {
        Path p = Paths.get("data/books.csv");
        List<String[]> rows = Csv.readRows(p, true);

        for (String[] row : rows) {
            int id = Integer.parseInt(row[0]);

            String title  = row[1];
            String author = row[2];
            String isbn   = row[3];

            int total = Integer.parseInt(row[4]);
            int avail = Integer.parseInt(row[5]);

            Book book = new Book(id, title, author, isbn, total, avail);
            bookMap.put(id, book);
        }
    }

    public static void saveBooks() {
        Path p = Paths.get("data/books.csv");

        String[] header = {"id","title","author","isbn","totalCopies","availableCopies"};
        List<String[]> rows = new ArrayList<>();

        for (Book b : bookMap.values()) {
            rows.add(new String[] {
                    String.valueOf(b.getId()),
                    b.getTitle(),
                    b.getAuthor(),
                    String.valueOf(b.getIsbn()),
                    String.valueOf(b.getTotalCopies()),
                    String.valueOf(b.getAvaibleCopies())
            });
        }

        Csv.writeRows(p, header, rows);
    }


    public Map<Integer, Book> getAll() {
        return bookMap;
    }

    public Collection<Book> getAllBooks() {
        return bookMap.values();
    }
}
