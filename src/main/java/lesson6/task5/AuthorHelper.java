package lesson6.task5;

import entity.Author;
import jakarta.persistence.Query;
import jakarta.persistence.criteria.*;
import org.hibernate.Session;
import packageBook.HibernateUtil;

import java.util.List;

public class AuthorHelper {

    public List<Author> getAuthorList() {
        try {
            Session session = HibernateUtil.getSessionFactory().openSession();


            CriteriaBuilder builder = session.getCriteriaBuilder();
            CriteriaQuery<Author> criteriaQuery = builder.createQuery(Author.class);
            Root<Author> root = criteriaQuery.from(Author.class);

            Predicate predicate = builder.like(builder.lower(root.get("name")), "%%");

            criteriaQuery.select(root).where(predicate);

            Query query = session.createQuery(criteriaQuery);
            List<Author> authorList = query.getResultList();
            return authorList;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void saveAuthor(Author author) {
        try {
            Session session = HibernateUtil.getSessionFactory().openSession();

            session.beginTransaction();
            session.persist(author);
            session.getTransaction().commit();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void deleteCriteria() {
        try {
            Session session = HibernateUtil.getSessionFactory().openSession();

            session.beginTransaction();


            CriteriaBuilder cb = session.getCriteriaBuilder();

            CriteriaDelete<Author> cd = cb.createCriteriaDelete(Author.class);

            Root<Author> root = cd.from(Author.class);

            cd.where(cb.like(root.<String>get("name"), "%1%"));


            session.createMutationQuery(cd).executeUpdate();

            session.getTransaction().commit();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void deleteCriteriaLogic() {
        try {
            Session session = HibernateUtil.getSessionFactory().openSession();
            session.beginTransaction();


            CriteriaBuilder cb = session.getCriteriaBuilder();

            CriteriaDelete<Author> cd = cb.createCriteriaDelete(Author.class);

            Root<Author> root = cd.from(Author.class);

            Predicate predicate1 =
                    cb.and(
                            cb.like(root.get("name"), "%author%"),
                            cb.like(root.get("lastName"), "%2%")
                    );

            Predicate predicate2 = cb.equal(root.get("name"), "%aLermontov%");

            cd.where(cb.or(predicate1, predicate2));

            session.createMutationQuery(cd).executeUpdate();

            session.getTransaction().commit();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public int updateName(Author author) {
        try {
            Session session = HibernateUtil.getSessionFactory().openSession();
            session.beginTransaction();
          String condition = """
update Author a set a.name = '1' where length(a.lastName) > 7""";

         int updateLine = session.createMutationQuery(condition).executeUpdate();
          session.getTransaction().commit();
return updateLine;
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
}
