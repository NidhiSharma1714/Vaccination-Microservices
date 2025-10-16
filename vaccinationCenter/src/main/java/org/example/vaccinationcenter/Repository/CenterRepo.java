package org.example.vaccinationcenter.Repository;

import org.example.vaccinationcenter.Entity.VaccinationCenter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CenterRepo extends JpaRepository<VaccinationCenter, Integer> {
}
