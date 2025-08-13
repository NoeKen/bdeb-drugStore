package org.bdeb.a10.projet.model;

import jakarta.persistence.*;

/**
 * Représente un patient. Hérite de User.
 */
@Entity
@Table(name = "patients")
public class Patient extends User {

    @Column(name = "age", nullable = false)
    private int age;

    @Column(name = "weight", nullable = false)
    private double weight;

    @Column(name = "allergies", length = 255)
    private String allergies;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Constructeur sans argument obligatoire pour JPA
    public Patient() {}

    public Patient(String name, String tel, int age, double weight, String allergies) {
        super(name, tel);
        this.age = age;
        this.weight = weight;
        this.allergies = allergies;
    }

    // Getters et setters
    public int getAge() {
        return age;
    }

    public double getWeight() {
        return weight;
    }

    public String getAllergies() {
        return allergies;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public void setAllergies(String allergies) {
        this.allergies = allergies;
    }

    @Override
    public String toString() {
        return  "\n\tnom = '" + super.getName() + '\'' +
                ", tel = '" + super.getTel() + '\'' +
                ", age = " + age +
                ", weight = " + weight +
                ", allergies = '" + allergies;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }
}
