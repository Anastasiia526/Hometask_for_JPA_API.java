package packageAnimal;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

import java.util.List;

public class AnimalHelper {
    public EntityManagerFactory emf;
    public EntityManager em;

    public AnimalHelper() {
        emf = Persistence.createEntityManagerFactory("my-persistence-unit");
        em = emf.createEntityManager();
    }


    public void addAnimal(Animal animal) {
        em.getTransaction().begin();
        em.persist(animal);
        em.getTransaction().commit();

    }

    public List<Animal> getAllAnimal() {
        em.getTransaction().begin();
        Query query = em.createQuery("SELECT animal FROM Animal animal");
        List<Animal> animals = query.getResultList();
        em.getTransaction().commit();
        return animals;
    }

    public Animal getAnimal(int id) {
        em.getTransaction().begin();
        Animal animal = em.find(Animal.class, id);
        em.getTransaction().commit();
        return animal;
    }

    public Animal removeAnimal(long id) {
        em.getTransaction().begin();
        Animal animal = em.find(Animal.class, id);
        em.refresh(animal);
        em.getTransaction().commit();
        return animal;
    }

}

