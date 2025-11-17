package com.vendormanagement.service;

import com.vendormanagement.dto.VendorRequestDTO;
import com.vendormanagement.dto.VendorResponseDTO;
import com.vendormanagement.entity.Vendor;
import com.vendormanagement.repository.VendorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class VendorService {
    
    private final VendorRepository vendorRepository;
    
    public VendorResponseDTO createVendor(VendorRequestDTO vendorRequestDTO) {
        // Check if vendor with email already exists
        if (vendorRepository.existsByEmail(vendorRequestDTO.getEmail())) {
            throw new RuntimeException("Vendor with email " + vendorRequestDTO.getEmail() + " already exists");
        }
        
        Vendor vendor = mapToEntity(vendorRequestDTO);
        Vendor savedVendor = vendorRepository.save(vendor);
        return mapToResponseDTO(savedVendor);
    }
    
    public VendorResponseDTO updateVendor(VendorRequestDTO vendorRequestDTO, Long id) {
        Vendor vendor = vendorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vendor not found with id: " + id));
        
        // Check if email is being changed and if new email already exists
        if (!vendor.getEmail().equals(vendorRequestDTO.getEmail()) && 
            vendorRepository.existsByEmail(vendorRequestDTO.getEmail())) {
            throw new RuntimeException("Vendor with email " + vendorRequestDTO.getEmail() + " already exists");
        }
        
        vendor.setName(vendorRequestDTO.getName());
        vendor.setEmail(vendorRequestDTO.getEmail());
        vendor.setPhone(vendorRequestDTO.getPhone());
        vendor.setAddress(vendorRequestDTO.getAddress());
        vendor.setCity(vendorRequestDTO.getCity());
        vendor.setState(vendorRequestDTO.getState());
        vendor.setCountry(vendorRequestDTO.getCountry());
        vendor.setZipCode(vendorRequestDTO.getZipCode());
        
        Vendor updatedVendor = vendorRepository.save(vendor);
        return mapToResponseDTO(updatedVendor);
    }
    
    public void deleteVendor(Long id) {
        if (!vendorRepository.existsById(id)) {
            throw new RuntimeException("Vendor not found with id: " + id);
        }
        vendorRepository.deleteById(id);
    }
    
    @Transactional(readOnly = true)
    public VendorResponseDTO getVendorById(Long id) {
        Vendor vendor = vendorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vendor not found with id: " + id));
        return mapToResponseDTO(vendor);
    }
    
    @Transactional(readOnly = true)
    public List<VendorResponseDTO> getAllVendors() {
        List<Vendor> vendors = vendorRepository.findAll();
        return vendors.stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }
    
    private Vendor mapToEntity(VendorRequestDTO dto) {
        Vendor vendor = new Vendor();
        vendor.setName(dto.getName());
        vendor.setEmail(dto.getEmail());
        vendor.setPhone(dto.getPhone());
        vendor.setAddress(dto.getAddress());
        vendor.setCity(dto.getCity());
        vendor.setState(dto.getState());
        vendor.setCountry(dto.getCountry());
        vendor.setZipCode(dto.getZipCode());
        return vendor;
    }
    
    private VendorResponseDTO mapToResponseDTO(Vendor vendor) {
        VendorResponseDTO dto = new VendorResponseDTO();
        dto.setId(vendor.getId());
        dto.setName(vendor.getName());
        dto.setEmail(vendor.getEmail());
        dto.setPhone(vendor.getPhone());
        dto.setAddress(vendor.getAddress());
        dto.setCity(vendor.getCity());
        dto.setState(vendor.getState());
        dto.setCountry(vendor.getCountry());
        dto.setZipCode(vendor.getZipCode());
        return dto;
    }
}

