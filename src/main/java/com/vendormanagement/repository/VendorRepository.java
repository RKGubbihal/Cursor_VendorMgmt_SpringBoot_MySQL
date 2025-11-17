package com.vendormanagement.repository;

import com.vendormanagement.entity.Vendor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VendorRepository extends JpaRepository<Vendor, Long> {
    
    boolean existsByEmail(String email);
}

