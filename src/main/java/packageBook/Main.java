package packageBook;

import entity.Author;
import entity.Book;

public class Main {
    public static void main(String[] args) {

        AuthorHelper authorHelper = new AuthorHelper();
        Author author = new Author();
        author.setName("Koko");
//authorHelper.addAuthor(author);

        Book book = new Book();
       book.setName("Тіні забутих предків");
        book.setAuthor(author);
        BookHelper bookHelper = new BookHelper();
//       bookHelper.addBook(book);

//
//        Book book1 = new Book();
//        book1.setName("Тигролови");
//        bookHelper.addBook(book1);
//
//        Book book2 = new Book();
//        book2.setName("Енеїда");
//        bookHelper.addBook(book2);

//        Book book3 = bookHelper.getBookById(3);
//        System.out.println(book3);
//        System.out.println("----------------");
//
//        bookHelper.getAllBooks().forEach(System.out::println);

//        bookHelper.updateBook(7L, "Вечори на хуторі біля Диканьки");

        bookHelper.bookByNameAuthor("Тіні забутих предків", "Koko");
    }
}
