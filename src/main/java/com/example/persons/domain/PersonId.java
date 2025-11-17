package com.example.persons.domain;

import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class PersonId implements Serializable {
    private String name;
    private String surname;
    private Integer age;

    public PersonId() { }

    public PersonId(String name, String surname, Integer age) {
        this.name = name;
        this.surname = surname;
        this.age = age;
    }

    public String getName() { return name; }
    public String getSurname() { return surname; }
    public Integer getAge() { return age; }

    public void setName(String name) { this.name = name; }
    public void setSurname(String surname) { this.surname = surname; }
    public void setAge(Integer age) { this.age = age; }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PersonId that)) return false;
        return Objects.equals(name, that.name)
                && Objects.equals(surname, that.surname)
                && Objects.equals(age, that.age);
    }

    @Override public int hashCode() {
        return Objects.hash(name, surname, age);
    }
}
