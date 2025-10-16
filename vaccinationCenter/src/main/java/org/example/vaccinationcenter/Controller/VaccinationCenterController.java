package org.example.vaccinationcenter.Controller;

import org.example.vaccinationcenter.Entity.VaccinationCenter;
import org.example.vaccinationcenter.Model.Citizen;
import org.example.vaccinationcenter.Model.RequiredResponse;
import org.example.vaccinationcenter.Repository.CenterRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@RestController
@RequestMapping("/vaccinationcenter")
public class VaccinationCenterController {

    @Autowired
    private CenterRepo centerRepo;

    @Autowired
    private RestTemplate restTemplate;

    // ✅ Add a new vaccination center
    @PostMapping("/add")
    public ResponseEntity<VaccinationCenter> addCenter(@RequestBody VaccinationCenter vaccinationCenter) {
        VaccinationCenter savedCenter = centerRepo.save(vaccinationCenter);
        return new ResponseEntity<>(savedCenter, HttpStatus.CREATED);
    }

    // ✅ Get center details by ID (including citizens from CitizenService)
    @GetMapping("/id/{id}")
    public ResponseEntity<RequiredResponse> getAllDataBasedOnCenterId(@PathVariable int id) {
        RequiredResponse response = new RequiredResponse();

        // Fetch center details from local DB
        VaccinationCenter center = centerRepo.findById(id).orElse(null);
        if (center == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        response.setCenter(center);

        // ✅ Fetch citizens registered for this center from CITIZENSERVICE
        try {
            // Must match the Eureka service name exactly (check Eureka dashboard)
            List<Citizen> citizens = restTemplate.getForObject(
                    "http://CITIZENSERVICE/citizen/center/" + id,
                    List.class
            );
            response.setCitizens(citizens);
        } catch (Exception e) {
            // Log the error, return empty list if citizen service fails
            System.err.println("⚠️ Error fetching citizens: " + e.getMessage());
            response.setCitizens(List.of());
        }

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
