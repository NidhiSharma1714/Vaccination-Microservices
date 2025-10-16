package org.example.citizenservice.Repository;

import org.example.citizenservice.Entity.Citizen;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CitizenRepo extends JpaRepository<Citizen, Integer> {
    List<Citizen> findByVaccinationCenterId(Integer id);
}
