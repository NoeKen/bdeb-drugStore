package org.bdeb.a10.projet.model;

import jakarta.persistence.*;

/**
 * Représente un médecin. Hérite de User.
 */
@Entity
@Table(name = "doctors")
// Héritage JPA — on suppose ici une stratégie JOINED (table séparée pour Doctor)
@PrimaryKeyJoinColumn(name = "user_id") // clé primaire jointe à User.id
public class Doctor extends User {

    @Column(name = "skill", nullable = false, length = 100)
    private String skill; // Spécialité du médecin
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    public Doctor() {}

    public Doctor(String name, String tel, String skill) {
        super(name, tel);
        this.skill = skill;
    }

    public String getSkill() {
        return skill;
    }

    public void setSkill(String skill) {
        this.skill = skill;
    }

    @Override
    public String toString() {
        return "Doctor{" + "name='" + name + "', tel='" + tel + "', skill='" + skill + "'}";
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }
}
