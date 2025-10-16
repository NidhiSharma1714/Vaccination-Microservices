package org.example.citizenservice.Controller;

import org.example.citizenservice.Entity.Citizen;
import org.example.citizenservice.Service.userService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/citizen")
public class CitizenController {

    @Autowired
    private userService service;

    // Test endpoint
    @RequestMapping(path = "/test")
    public ResponseEntity<String> test() {
        return new ResponseEntity<>("Hello World", HttpStatus.OK);
    }

    // Add new citizen
    @PostMapping("/add")
    public ResponseEntity<Citizen> addCitizen(@RequestBody Citizen newCitizen){
        if (newCitizen.getVaccinationCenterId() == null) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }

        Citizen saved = service.addCitizen(newCitizen);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // Fetch citizen by citizen ID
    @GetMapping("/id/{id}")
    public ResponseEntity<?> getByCitizenId(@PathVariable int id) {
        Citizen citizen = service.getById(id);

        if (citizen == null) {
            return new ResponseEntity<>("Citizen not found with ID: " + id, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(citizen, HttpStatus.OK);
    }

    // Fetch citizens by vaccination center ID
    @GetMapping("/center/{centerId}")
    public ResponseEntity<?> getByVaccinationCenter(@PathVariable int centerId) {
        List<Citizen> citizens = service.getByVaccinationCenterId(centerId);

        if (citizens.isEmpty()) {
            return new ResponseEntity<>("No citizens found for vaccination center ID: " + centerId, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(citizens, HttpStatus.OK);
    }
}
