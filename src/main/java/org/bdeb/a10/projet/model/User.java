package org.bdeb.a10.projet.model;

import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.Column;

/**
 * Classe de base représentant un utilisateur du système (Patient ou Médecin).
 */
@MappedSuperclass
public class User {

    @Column(name = "name", nullable = false, length = 100)
    protected String name;

    @Column(name = "tel", nullable = false, length = 20)
    protected String tel;

    public User() {}

    public User(String name, String tel) {
        this.name = name;
        this.tel = tel;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getTel() {
        return tel;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    @Override
    public String toString() {
        return "User{name='" + name + "', tel='" + tel + "'}";
    }
}
