package services;

import classes.Book;
import classes.Loan;
import storage.Csv;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class LoanCsvStore {

    private static Map<Integer, Loan> loanMap = new HashMap<>();

    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ISO_LOCAL_DATE;
// ou DateTimeFormatter.ofPattern("yyyy-MM-dd")

    private static LocalDate parseDateOrNull(String s) {
        if (s == null) return null;
        s = s.trim();
        if (s.isEmpty()) return null;
        return LocalDate.parse(s, DATE_FMT);
    }

    public static void loadAll() {
        Path p = Paths.get("data/loans.csv");
        List<String[]> rows = Csv.readRows(p, true);

        for (String[] row : rows) {
            int id = Integer.parseInt(row[0]);
            int userId = Integer.parseInt(row[1]);
            int bookId = Integer.parseInt(row[2]);

            LocalDate loanDate   = LocalDate.parse(row[3], DATE_FMT);
            LocalDate dueDate    = LocalDate.parse(row[4], DATE_FMT);
            LocalDate returnDate = parseDateOrNull(row[5]);

            Loan loan = new Loan(id, userId, bookId, loanDate, dueDate, returnDate);
            loanMap.put(id, loan);
        }
    }

    public static void saveLoans() {
        Path p = Paths.get("data/loans.csv");

        String[] header = {"id","userId","bookId","loanDate","dueDate","returnDate"};
        List<String[]> rows = new ArrayList<>();

        for (Loan l : loanMap.values()) {
            rows.add(new String[] {
                    String.valueOf(l.getId()),
                    String.valueOf(l.getUserId()),
                    String.valueOf(l.getBookId()),
                    l.getLoanDate().format(DATE_FMT),
                    l.getDueDate().format(DATE_FMT),
                    (l.getReturnDate() == null) ? "" : l.getReturnDate().format(DATE_FMT)
            });
        }

        Csv.writeRows(p, header, rows);
    }


    public Map<Integer, Loan> getAll() {
        return loanMap;
    }

    public Collection<Loan> getAllLoans() {
        return loanMap.values();
    }
}
