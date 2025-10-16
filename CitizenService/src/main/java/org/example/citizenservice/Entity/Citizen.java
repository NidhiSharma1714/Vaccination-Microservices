package org.example.citizenservice.Entity;

import jakarta.persistence.*;

@Entity
public class Citizen {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    private Integer vaccinationCenterId;

    // Default constructor
    public Citizen() {
    }

    // All-args constructor
    public Citizen(int id, String name, Integer vaccinationCenterId) {
        this.id = id;
        this.name = name;
        this.vaccinationCenterId = vaccinationCenterId;
    }

    // Getters and setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getVaccinationCenterId() {
        return vaccinationCenterId;
    }

    public void setVaccinationCenterId(Integer vaccinationCenterId) {
        this.vaccinationCenterId = vaccinationCenterId;
    }
}
