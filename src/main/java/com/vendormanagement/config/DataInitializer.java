package com.vendormanagement.config;

import com.vendormanagement.entity.Vendor;
import com.vendormanagement.repository.VendorRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {
    
    private final VendorRepository vendorRepository;
    
    @Override
    public void run(String... args) throws Exception {
        // Check if data already exists
        if (vendorRepository.count() > 0) {
            log.info("Vendor data already exists. Skipping data initialization.");
            return;
        }
        
        log.info("Initializing sample vendor data...");
        
        // Sample Vendor 1
        Vendor vendor1 = new Vendor();
        vendor1.setName("ABC Corporation");
        vendor1.setEmail("contact@abccorp.com");
        vendor1.setPhone("+1-234-567-8900");
        vendor1.setAddress("123 Main Street");
        vendor1.setCity("New York");
        vendor1.setState("NY");
        vendor1.setCountry("USA");
        vendor1.setZipCode("10001");
        vendorRepository.save(vendor1);
        log.info("Created vendor: {}", vendor1.getName());
        
        // Sample Vendor 2
        Vendor vendor2 = new Vendor();
        vendor2.setName("XYZ Technologies");
        vendor2.setEmail("info@xyztech.com");
        vendor2.setPhone("+1-555-123-4567");
        vendor2.setAddress("456 Tech Boulevard");
        vendor2.setCity("San Francisco");
        vendor2.setState("CA");
        vendor2.setCountry("USA");
        vendor2.setZipCode("94102");
        vendorRepository.save(vendor2);
        log.info("Created vendor: {}", vendor2.getName());
        
        // Sample Vendor 3
        Vendor vendor3 = new Vendor();
        vendor3.setName("Global Supplies Inc");
        vendor3.setEmail("sales@globalsupplies.com");
        vendor3.setPhone("+1-312-789-0123");
        vendor3.setAddress("789 Commerce Drive");
        vendor3.setCity("Chicago");
        vendor3.setState("IL");
        vendor3.setCountry("USA");
        vendor3.setZipCode("60601");
        vendorRepository.save(vendor3);
        log.info("Created vendor: {}", vendor3.getName());
        
        // Sample Vendor 4
        Vendor vendor4 = new Vendor();
        vendor4.setName("Premium Services Ltd");
        vendor4.setEmail("contact@premiumservices.com");
        vendor4.setPhone("+1-713-456-7890");
        vendor4.setAddress("321 Business Park");
        vendor4.setCity("Houston");
        vendor4.setState("TX");
        vendor4.setCountry("USA");
        vendor4.setZipCode("77001");
        vendorRepository.save(vendor4);
        log.info("Created vendor: {}", vendor4.getName());
        
        // Sample Vendor 5
        Vendor vendor5 = new Vendor();
        vendor5.setName("Quality Products Co");
        vendor5.setEmail("info@qualityproducts.com");
        vendor5.setPhone("+1-305-234-5678");
        vendor5.setAddress("654 Industrial Avenue");
        vendor5.setCity("Miami");
        vendor5.setState("FL");
        vendor5.setCountry("USA");
        vendor5.setZipCode("33101");
        vendorRepository.save(vendor5);
        log.info("Created vendor: {}", vendor5.getName());
        
        log.info("Data initialization completed. Total vendors created: {}", vendorRepository.count());
    }
}

