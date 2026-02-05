package classes;

public class Book {

    private int id;
    private String title;
    private String author;
    private String isbn;
    private int totalCopies;
    private int avaibleCopies;


    public Book(int id, String title, String author, String isbn, int totalCopies, int avaibleCopies) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.totalCopies = totalCopies;
        this.avaibleCopies = avaibleCopies;
    }

    public Integer getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public int getTotalCopies() {
        return totalCopies;
    }

    public void setTotalCopies(int totalCopies) {
        this.totalCopies = totalCopies;
    }

    public int getAvaibleCopies() {
        return avaibleCopies;
    }

    public void setAvaibleCopies(int avaibleCopies) {
        this.avaibleCopies = avaibleCopies;
    }

    public void addCopies(int n) {
        this.totalCopies += 1;
        this.avaibleCopies += 1;
    }

    public void removeCopies(int n) {
        this.totalCopies -= 1;
        this.avaibleCopies -= 1;
    }

    public boolean canBorrow() {
        return this.avaibleCopies > 0;
    }

    public void borrowOne() {
        this.totalCopies -= 1;
        this.avaibleCopies -= 1;
    }

    public void returnOne() {
        this.totalCopies += 1;
        this.avaibleCopies += 1;
    }

    public String toString() {
        return "Book{" +
                "id="+id+
                ", title='"+title+'\''+
                ", author= '"+author+'\''+
                ", isbn='"+isbn+'\''+
                ", totalCopies='"+totalCopies+
                ", availableCopies="+avaibleCopies+
                '}';
    }
}
