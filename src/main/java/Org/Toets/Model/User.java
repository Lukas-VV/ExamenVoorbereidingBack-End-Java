package Org.Toets.Model;

import java.util.Objects;

public class User {
    private String Name;
    private String surName;
    private int age;

    public User(String name, String surName, int age) {
        this.Name = name;
        this.surName = surName;
        this.age = age;
    }

    public void setName(String name) {
        Name = name;
    }

    public void setSurName(String surName) {
        this.surName = surName;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return Name;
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
        return age == user.age && Objects.equals(Name, user.Name) && Objects.equals(surName, user.surName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(Name, surName, age);
    }

    @Override
    public String toString() {
        return "User{" +
                "Name='" + Name + '\'' +
                ", surName='" + surName + '\'' +
                ", age=" + age +
                '}';
    }
}
