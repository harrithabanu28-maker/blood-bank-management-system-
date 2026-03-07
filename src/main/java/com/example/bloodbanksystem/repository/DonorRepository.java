package com.example.bloodbanksystem.repository;

import com.example.bloodbanksystem.model.Donor; // Make sure this import is here
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DonorRepository extends JpaRepository<Donor, Long> {
    
    // CORRECTED: Changed from findByBloodType to findByBloodGroup
    List<Donor> findByBloodGroup(String bloodGroup); 
}