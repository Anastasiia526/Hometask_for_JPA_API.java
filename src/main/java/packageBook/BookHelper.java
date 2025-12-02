package packageBook;

import entity.Book;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.List;

public class BookHelper {
    SessionFactory factory = new Configuration().configure().buildSessionFactory();

    public void addBook(Book book) {
        Session session = factory.openSession();
        session.beginTransaction();
        session.persist(book);
        session.getTransaction().commit();
    }

    public void updateBook(long id, String name) {
        Session session = factory.openSession();
        session.beginTransaction();
        Book book = new Book();
        book.setId(id);
        book.setName(name);
        session.merge(book);
        session.getTransaction().commit();
        System.out.println("New book title by Id: " + id + " is " + name);
    }

    public List<Book> getAllBooks() {
        Session session = factory.openSession();
        session.beginTransaction();
        List<Book> books = session.createQuery("FROM Book ", Book.class).getResultList();
        session.getTransaction().commit();
        return books;
    }

    public Book getBookById(long id) {
        Session session = factory.openSession();
        session.beginTransaction();
        Book book = session.find(Book.class, id);
        session.getTransaction().commit();
        return book;
    }

}
