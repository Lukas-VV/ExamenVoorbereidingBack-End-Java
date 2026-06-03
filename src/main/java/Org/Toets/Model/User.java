package Org.Toets.Model;

import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

import java.util.Objects;

@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name")
    @NotBlank(message = "Naam moet ingevuld worden")
    private String name;

    @Column(name = "sur_name")
    @NotBlank
    private String surName;

    @Column(name = "age")
    @Min(value = 0, message = "Leeftijd mag niet lager als 0")
    @Max(value = 100, message = "Leeftijd kan niet hoger als 100 zijn")
    private int age;

    public User(String name, String surname, int age) {
        setName(name);
        setAge(age);
        setSurName(surname);
    }

    protected User() {
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSurName(String surname) {
        this.surName = surname;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSurName() {
        return surName;
    }

    public int getAge() {
        return age;
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return age == user.age && Objects.equals(name, user.name) && Objects.equals(surName, user.surName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, surName, age);
    }

    @Override
    public String toString() {
        return "User{" +
                "Id='" + id + '\'' +
                "Name='" + name + '\'' +
                ", surName='" + surName + '\'' +
                ", age=" + age +
                '}';
    }
}
