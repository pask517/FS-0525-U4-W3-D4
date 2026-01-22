package andreapascarella.dao;

import andreapascarella.entities.Animal;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class AnimalsDAO {
    private EntityManager em;

    public AnimalsDAO(EntityManager em) {
        this.em = em;
    }

    public void save(Animal newAnimal) {
        EntityTransaction transaction = em.getTransaction();

        transaction.begin();

        em.persist(newAnimal);

        transaction.commit();

        System.out.println("L'animale " + newAnimal.getName() + " é stato creato con successo");
    }
}
