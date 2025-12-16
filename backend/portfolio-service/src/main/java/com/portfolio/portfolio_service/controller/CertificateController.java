package com.portfolio.portfolio_service.controller;

import com.portfolio.portfolio_service.dto.CertificateDto;
import com.portfolio.portfolio_service.dto.CertificateRequest;
import com.portfolio.portfolio_service.service.CertificateService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/certificates")
@RequiredArgsConstructor
@Tag(name = "Certificates")
public class CertificateController {
    
    private final CertificateService certificateService;
    
    @GetMapping
    @Operation(summary = "Get all certificates")
    public ResponseEntity<List<CertificateDto>> getAllCertificates(
            @RequestParam(required = false) String category) {
        if (category != null && !category.isEmpty()) {
            return ResponseEntity.ok(certificateService.getCertificatesByCategory(category));
        }
        return ResponseEntity.ok(certificateService.getAllCertificates());
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Get certificate by ID")
    public ResponseEntity<CertificateDto> getCertificateById(@PathVariable Long id) {
        return ResponseEntity.ok(certificateService.getCertificateById(id));
    }
    
    @PostMapping
    @Operation(summary = "Create certificate")
    @SecurityRequirement(name = "Bearer Authentication")
    public ResponseEntity<CertificateDto> createCertificate(@Valid @RequestBody CertificateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(certificateService.createCertificate(request));
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "Update certificate")
    @SecurityRequirement(name = "Bearer Authentication")
    public ResponseEntity<CertificateDto> updateCertificate(@PathVariable Long id, @Valid @RequestBody CertificateRequest request) {
        return ResponseEntity.ok(certificateService.updateCertificate(id, request));
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete certificate")
    @SecurityRequirement(name = "Bearer Authentication")
    public ResponseEntity<Void> deleteCertificate(@PathVariable Long id) {
        certificateService.deleteCertificate(id);
        return ResponseEntity.noContent().build();
    }
}

