package com.example.bloodbanksystem.controller;

import com.example.bloodbanksystem.model.Donor;
import com.example.bloodbanksystem.service.DonorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/donors") // All endpoints in this class will start with /api/donors
public class DonorController {

    // Inject the service to use its business logic
    @Autowired
    private DonorService donorService;

    // This creates the endpoint: POST /api/donors
    // Postman will use this to create a new donor.
    @PostMapping
    public ResponseEntity<Donor> createDonor(@RequestBody Donor donor) {
        Donor newDonor = donorService.registerDonor(donor);
        return new ResponseEntity<>(newDonor, HttpStatus.CREATED);
    }

    // This creates the endpoint: GET /api/donors
    // Postman will use this to get all donors.
    @GetMapping
    public List<Donor> getAllDonors() {
        return donorService.getAllDonors();
    }

    // This creates the endpoint: GET /api/donors/1 (or /2, /3, etc.)
    // Postman will use this to get a single donor by their ID.
    @GetMapping("/{id}")
    public ResponseEntity<Donor> getDonorById(@PathVariable Long id) {
        Donor donor = donorService.getDonorById(id);
        return ResponseEntity.ok(donor);
    }
}