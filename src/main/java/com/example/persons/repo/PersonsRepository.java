package com.example.persons.repo;

import com.example.persons.domain.Person;
import com.example.persons.domain.PersonId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PersonsRepository extends JpaRepository<Person, PersonId> {

    // CRUD уже есть в JpaRepository (save, findAll, deleteById и т.д.)

    // 1) По городу
    List<Person> findByCityOfLiving(String city);

    // 2) Возраст меньше переданного age, сортировка по возрастанию
    List<Person> findByAgeLessThanOrderByAgeAsc(int age);

    // 3) Имя + фамилия → Optional<Person>
    Optional<Person> findByNameAndSurname(String name, String surname);
}
