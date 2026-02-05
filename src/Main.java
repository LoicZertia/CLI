import classes.Loan;
import classes.User;
import services.BookCsvStore;
import services.LoanCsvStore;
import services.UserCsvStore;
import storage.Csv;

void main(String[] args) {
    UserCsvStore store = new UserCsvStore();
    store.loadAll();

    store.getAll().put(
            99,
            new User(99, "Test", "User", "test@mail.com")
    );

    store.saveUsers();

    LoanCsvStore loanStore = new LoanCsvStore();
    BookCsvStore bookStore = new BookCsvStore();
    LoanCsvStore.loadAll();
    BookCsvStore.loadAll();

    System.out.println(bookStore.getAllBooks());
    System.out.println(loanStore.getAllLoans());
}