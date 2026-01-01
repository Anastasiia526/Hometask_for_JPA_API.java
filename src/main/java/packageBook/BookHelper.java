package packageBook;


import entity.Author;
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
        Book book = session.find(Book.class, id);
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
       try {
           Session session = factory.openSession();
           session.beginTransaction();
           return session.createQuery("FROM Book WHERE id = :id", Book.class)
                   .setParameter("id", id).uniqueResult();
       } catch (Exception e) {
           throw new RuntimeException(e);
       }

    }

    public void bookByNameAuthor(String bookName, String authorName) {
        Session session = factory.openSession();
        session.beginTransaction();
        Object[] result = session.createQuery("SELECT b.name, a.name FROM Book b JOIN b.author a WHERE b.name = :bookName AND a.name = :authorName", Object[].class)
                .setParameter("bookName", bookName)
                .setParameter("authorName", authorName)
                .uniqueResult();
        session.getTransaction().commit();
        System.out.println("Book name=" + result[0] + ", Author=" + result[1]);
    }

    public void deleteBook(long id) {
        Session session = factory.openSession();
        session.beginTransaction();
        Book book = session.createQuery("FROM Book b WHERE b.id = :id", Book.class)
                .setParameter("id", id).uniqueResult();
        session.remove(book);
        session.getTransaction().commit();
    }

    public void deleteBookByAuthor(String authorName) {
        Session session = factory.openSession();
        session.beginTransaction();
        session.createQuery("DELETE FROM Book b WHERE b.author.name = :authorName")
                .setParameter("authorName", authorName)
                .executeUpdate();

        session.getTransaction().commit();
    }
}
