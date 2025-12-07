package packageBook;

import entity.Author;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import java.util.List;

public class AuthorHelper {

    private SessionFactory sessionFactory;

    public AuthorHelper() {
        sessionFactory = HibernateUtil.getSessionFactory();
    }

    public List<Author> getAuthorList() {
        // открыть сессию - для манипуляции с персист. объектами
        Session session = sessionFactory.openSession();


        // этап подготовки запроса

        // объект-конструктор запросов для Criteria API
        CriteriaBuilder cb = session.getCriteriaBuilder();// не использовать session.createCriteria, т.к. deprecated

        CriteriaQuery cq = cb.createQuery(Author.class);

        Root<Author> root = cq.from(Author.class);// первостепенный, корневой entity (в sql запросе - from)


        cq.select(root);// необязательный оператор, если просто нужно получить все значения


        //этап выполнения запроса
        Query query = session.createQuery(cq);

        List<Author> authorList = query.getResultList();

        session.close();

        return authorList;
    }

    public Author getAuthorById(long id) {
        Session session = sessionFactory.openSession();
        Author author = session.find(Author.class, id); // получение объекта по id
        session.close();
        return author;
    }

    public Author addAuthor(Author author) {

        Session session = sessionFactory.openSession();

//        Author author1 = session.get(Author.class, 38L);
//        author1.setName("Gogol4444");
//        author1.setLastName("Mikola");

//        Author author1 = new Author();
//        author1.setName(author.getName());

        session.beginTransaction();

//        for (int i = 0; i < 200; i++) {
//            Author author2 = new Author();
//            author2.setName(author.getName());
//            session.persist(author2);
//            if (i % 10 == 0) {
//                session.flush();
//
//            }
//        }

        session.persist(author); // сгенерит ID и вставит в объект


//        for (int i = 0; i < 2000; i++){
//            if(i % 20 == 0){
//                session.flush();
//            }
//        }

        session.getTransaction().commit();

        session.close();


        return author;

    }
}
