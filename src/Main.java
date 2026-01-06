public class Main {
    public static void main(String[] args) {
        Author author = new Author(" Джоан ", " Роулинг ");
        Book book = new Book(" Гарри Поттер и Орден Феникса ", 2007, author);

        Author author1 = new Author(" Джоан ", " Роулинг ");
        Book book1 = new Book(" Гарри Поттер и Кубок огня ", 2005, author1);

        System.out.println("Книга: " + book.getNameBook() + "\nГод публикации: " + book.getYears() + "\nАвтор: " + book.getAuthor().getNameAuthor() + book.getAuthor().getSurnameAuthor());
        System.out.println("=====================================");
        System.out.println("Книга: " + book1.getNameBook() + "\nГод публикации: " + book1.getYears() + "\nАвтор: " + book1.getAuthor().getNameAuthor() + book.getAuthor().getSurnameAuthor());
        book.setYears(2026);
        System.out.println("=====================================");
        System.out.println("Книга: " + book.getNameBook() + "\nГод публикации (изменено): " + book.getYears());
    }
}



