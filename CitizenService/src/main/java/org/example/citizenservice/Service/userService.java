package org.example.citizenservice.Service;

import org.example.citizenservice.Entity.Citizen;
import org.example.citizenservice.Repository.CitizenRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class userService {

    @Autowired
    private CitizenRepo repo;

    public Citizen addCitizen(Citizen citizen) {
        return repo.save(citizen);
    }

    public List<Citizen> getByVaccinationCenterId(Integer id) {
        return repo.findByVaccinationCenterId(id);
    }

    public Citizen getById(Integer id) {
        return repo.findById(id).orElse(null);
    }
}
