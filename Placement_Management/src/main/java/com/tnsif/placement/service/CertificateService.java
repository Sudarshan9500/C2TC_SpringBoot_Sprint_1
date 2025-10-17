package com.tnsif.placement.service;

import com.tnsif.placement.entity.Certificate;
import com.tnsif.placement.repository.CertificateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CertificateService {

    @Autowired
    private CertificateRepository certificateRepository;

    // Create or Save Certificate
    public Certificate saveCertificate(Certificate certificate) {
        return certificateRepository.save(certificate);
    }

    // Get All Certificates
    public List<Certificate> getAllCertificates() {
        return certificateRepository.findAll();
    }

    // Get Certificate by Id
    public Certificate getCertificateById(Long id) {
        return certificateRepository.findById(id).orElse(null);
    }

    // ✅ Update Certificate
    public Certificate updateCertificate(Long id, Certificate updatedCertificate) {
        return certificateRepository.findById(id)
                .map(certificate -> {
                    certificate.setYear(updatedCertificate.getYear());
                    certificate.setDescription(updatedCertificate.getDescription());
                    return certificateRepository.save(certificate);
                })
                .orElseThrow(() -> new RuntimeException("Certificate not found with id " + id));
    }

    // Delete Certificate
    public void deleteCertificate(Long id) {
        certificateRepository.deleteById(id);
    }
}
