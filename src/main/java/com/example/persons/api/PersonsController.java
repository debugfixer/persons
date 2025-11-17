package com.example.persons.api;

import com.example.persons.domain.Person;
import com.example.persons.repo.PersonsRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/persons")
public class PersonsController {

    private final PersonsRepository repo;

    public PersonsController(PersonsRepository repo) {
        this.repo = repo;
    }

    // GET /persons/by-city?city=Moscow
    @GetMapping("/by-city")
    public List<Person> byCity(@RequestParam String city) {
        return repo.getPersonsByCity(city);
    }
}
