package utils;

import classes.Book;
import classes.Loan;
import classes.User;
import services.BookCsvStore;
import services.LoanCsvStore;

import java.time.LocalDate;
import java.util.UUID;

public class BookManager {

    private final BookCsvStore bookStore;
    private final LoanCsvStore loanStore;

    public BookManager(BookCsvStore bookStore, LoanCsvStore loanStore) {
        this.bookStore = bookStore;
        this.loanStore = loanStore;
    }

    public boolean borrowBook(User user, Book book) {
        if(book.getAvaibleCopies() >= 1) {
            book.setAvaibleCopies(book.getAvaibleCopies()-1);
            Loan loan = new Loan((int) (Math.random() * ( 5000 - 1 )), user.getId(), book.getId(), LocalDate.now(), LocalDate.now().plusDays(14), null);

            BookCsvStore.saveBooks();
            LoanCsvStore.saveLoans();
            return true;
        }else{
            return false;
        }
    }

    public boolean returnBook(User user, Book book, Loan loan) {
        if(loan.getBookId() == book.getId() && loan.getUserId() == user.getId()) {
            loan.setReturnDate(LocalDate.now());
            book.setAvaibleCopies(book.getAvaibleCopies()+1);

            BookCsvStore.saveBooks();
            LoanCsvStore.saveLoans();
            return true;
        }else{
            return false;
        }
    }
}
