package com.example.persons.api;

import com.example.persons.domain.Person;
import com.example.persons.domain.PersonId;
import com.example.persons.repo.PersonsRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/persons")
public class PersonsController {

    private final PersonsRepository repository;

    public PersonsController(PersonsRepository repository) {
        this.repository = repository;
    }

    // ===== Базовый CRUD =====

    // Получить всех
    @GetMapping
    public List<Person> getAll() {
        return repository.findAll();
    }

    // Создать
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Person create(@RequestBody Person person) {
        return repository.save(person);
    }

    // Обновить
    @PutMapping
    public Person update(@RequestBody Person person) {
        return repository.save(person);
    }

    // Удалить по составному ключу (name+surname+age в query params)
    @DeleteMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(
            @RequestParam String name,
            @RequestParam String surname,
            @RequestParam int age
    ) {
        PersonId id = new PersonId(name, surname, age);
        repository.deleteById(id);
    }

    // ===== Методы по заданию =====

    // 1) По городу: /persons/by-city?city=Moscow
    @GetMapping("/by-city")
    public List<Person> getByCity(@RequestParam String city) {
        return repository.findByCityOfLiving(city);
    }

    // 2) Младше возраста: /persons/younger-than?age=30
    @GetMapping("/younger-than")
    public List<Person> getYoungerThan(@RequestParam int age) {
        return repository.findByAgeLessThanOrderByAgeAsc(age);
    }

    // 3) По имени и фамилии: /persons/by-name-and-surname?name=Ivan&surname=Petrov
    @GetMapping("/by-name-and-surname")
    public ResponseEntity<Person> getByNameAndSurname(
            @RequestParam String name,
            @RequestParam String surname
    ) {
        return repository.findByNameAndSurname(name, surname)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
