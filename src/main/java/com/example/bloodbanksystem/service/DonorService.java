package com.example.bloodbanksystem.service;

import com.example.bloodbanksystem.exception.ResourceNotFoundException;
import com.example.bloodbanksystem.model.Donor;
import com.example.bloodbanksystem.repository.DonorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; // Import this

import java.util.List;

@Service
public class DonorService {

    @Autowired
    private DonorRepository donorRepository;

    // 1. INJECT THE BLOOD STOCK SERVICE
    @Autowired
    private BloodStockService bloodStockService;

    // 2. MAKE THIS METHOD @Transactional
    @Transactional // This ensures both operations (save donor, update stock) complete or fail together
    public Donor registerDonor(Donor donor) {
        // First, save the donor
        Donor savedDonor = donorRepository.save(donor);
        
        // 3. ADD THIS LINE:
        // Now, update the blood stock (assuming 1 donation = 1 unit)
        bloodStockService.addStock(savedDonor.getBloodGroup(), 1);
        
        return savedDonor;
    }

    // Get all donors
    public List<Donor> getAllDonors() {
        return donorRepository.findAll();
    }

    // Get a single donor by ID
    public Donor getDonorById(Long id) {
        return donorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Donor not found with id: " + id));
    }

    // Update a donor
    public Donor updateDonor(Long id, Donor donorDetails) {
        Donor existingDonor = getDonorById(id); // This already handles the "not found" case

        existingDonor.setName(donorDetails.getName());
        existingDonor.setBloodGroup(donorDetails.getBloodGroup());
        existingDonor.setContactNumber(donorDetails.getContactNumber());
        
        return donorRepository.save(existingDonor);
    }

    // Delete a donor
    public void deleteDonor(Long id) {
        Donor existingDonor = getDonorById(id); // Ensures donor exists before trying to delete
        donorRepository.delete(existingDonor);
    }
}