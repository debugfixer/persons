package com.example.persons.repo;

import com.example.persons.domain.Person;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PersonsRepository {

    @PersistenceContext
    private EntityManager em;

    // По заданию нужен метод getPersonsByCity(String city).
    // Делаем фильтрацию на стороне БД (JPQL), что эффективнее, чем тащить всех и фильтровать в памяти.
    public List<Person> getPersonsByCity(String city) {
        return em.createQuery("""
                SELECT p FROM Person p
                WHERE LOWER(p.cityOfLiving) = LOWER(:city)
                """, Person.class)
                .setParameter("city", city)
                .getResultList();
    }

    // Дополнительно пригодится: сохранить/обновить
    public Person save(Person p) {
        return em.merge(p);
    }
}
