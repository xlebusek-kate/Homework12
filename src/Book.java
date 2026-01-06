public class Book {
    private String nameBook;
    private int years;
    private Author author;

    public Book(String nameBook, int years, Author author) {
        this.nameBook = nameBook;
        this.years = years;
        this.author = author;
    }

    public String getNameBook() {
        return this.nameBook;
    }

    public int getYears() {
        return this.years;
    }

    public Author getAuthor() {
        return this.author;
    }

    public void setYears(int years) {
        this.years = years;
    }
}
