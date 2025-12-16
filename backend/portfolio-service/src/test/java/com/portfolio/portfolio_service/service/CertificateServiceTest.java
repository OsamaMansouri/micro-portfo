package com.portfolio.portfolio_service.service;

import com.portfolio.portfolio_service.dto.CertificateDto;
import com.portfolio.portfolio_service.dto.CertificateRequest;
import com.portfolio.portfolio_service.entity.Certificate;
import com.portfolio.portfolio_service.mapper.PortfolioMapper;
import com.portfolio.portfolio_service.repository.CertificateRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("CertificateService Unit Tests")
class CertificateServiceTest {

    @Mock
    private CertificateRepository certificateRepository;

    @Mock
    private PortfolioMapper mapper;

    @InjectMocks
    private CertificateService certificateService;

    private Certificate testCertificate;
    private CertificateDto testCertificateDto;
    private CertificateRequest testCertificateRequest;

    @BeforeEach
    void setUp() {
        testCertificate = new Certificate();
        testCertificate.setId(1L);
        testCertificate.setName("AWS Certified Solutions Architect");
        testCertificate.setIssuer("Amazon Web Services");
        testCertificate.setDate("2024-01-15");
        testCertificate.setCategory("Cloud");
        testCertificate.setBadge("https://example.com/badge.png");

        testCertificateDto = new CertificateDto();
        testCertificateDto.setId(1L);
        testCertificateDto.setName("AWS Certified Solutions Architect");
        testCertificateDto.setIssuer("Amazon Web Services");
        testCertificateDto.setDate("2024-01-15");
        testCertificateDto.setCategory("Cloud");
        testCertificateDto.setBadge("https://example.com/badge.png");

        testCertificateRequest = new CertificateRequest();
        testCertificateRequest.setName("AWS Certified Solutions Architect");
        testCertificateRequest.setIssuer("Amazon Web Services");
        testCertificateRequest.setDate("2024-01-15");
        testCertificateRequest.setCategory("Cloud");
        testCertificateRequest.setBadge("https://example.com/badge.png");
    }

    @Test
    @DisplayName("GetAllCertificates should return all certificates")
    void testGetAllCertificates() {
        // Given
        List<Certificate> certificates = Arrays.asList(testCertificate);
        when(certificateRepository.findAll()).thenReturn(certificates);
        when(mapper.toCertificateDto(testCertificate)).thenReturn(testCertificateDto);

        // When
        List<CertificateDto> result = certificateService.getAllCertificates();

        // Then
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("AWS Certified Solutions Architect");
        verify(certificateRepository).findAll();
        verify(mapper).toCertificateDto(testCertificate);
    }

    @Test
    @DisplayName("GetCertificatesByCategory should return certificates by category")
    void testGetCertificatesByCategory() {
        // Given
        List<Certificate> certificates = Arrays.asList(testCertificate);
        when(certificateRepository.findByCategory("Cloud")).thenReturn(certificates);
        when(mapper.toCertificateDto(testCertificate)).thenReturn(testCertificateDto);

        // When
        List<CertificateDto> result = certificateService.getCertificatesByCategory("Cloud");

        // Then
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getCategory()).isEqualTo("Cloud");
        verify(certificateRepository).findByCategory("Cloud");
    }

    @Test
    @DisplayName("GetCertificateById should return certificate when found")
    void testGetCertificateByIdSuccess() {
        // Given
        when(certificateRepository.findById(1L)).thenReturn(Optional.of(testCertificate));
        when(mapper.toCertificateDto(testCertificate)).thenReturn(testCertificateDto);

        // When
        CertificateDto result = certificateService.getCertificateById(1L);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo("AWS Certified Solutions Architect");
        verify(certificateRepository).findById(1L);
    }

    @Test
    @DisplayName("GetCertificateById should throw exception when not found")
    void testGetCertificateByIdNotFound() {
        // Given
        when(certificateRepository.findById(999L)).thenReturn(Optional.empty());

        // When/Then
        assertThatThrownBy(() -> certificateService.getCertificateById(999L))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Certificate not found");
        verify(certificateRepository).findById(999L);
    }

    @Test
    @DisplayName("CreateCertificate should create and return certificate")
    void testCreateCertificate() {
        // Given
        when(mapper.toCertificate(testCertificateRequest)).thenReturn(testCertificate);
        when(certificateRepository.save(testCertificate)).thenReturn(testCertificate);
        when(mapper.toCertificateDto(testCertificate)).thenReturn(testCertificateDto);

        // When
        CertificateDto result = certificateService.createCertificate(testCertificateRequest);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo("AWS Certified Solutions Architect");
        verify(mapper).toCertificate(testCertificateRequest);
        verify(certificateRepository).save(testCertificate);
    }

    @Test
    @DisplayName("UpdateCertificate should update and return certificate")
    void testUpdateCertificate() {
        // Given
        CertificateRequest updateRequest = new CertificateRequest();
        updateRequest.setName("Updated Certificate");
        updateRequest.setIssuer("Updated Issuer");
        updateRequest.setDate("2025-01-15");

        when(certificateRepository.findById(1L)).thenReturn(Optional.of(testCertificate));
        when(certificateRepository.save(any(Certificate.class))).thenReturn(testCertificate);
        when(mapper.toCertificateDto(any(Certificate.class))).thenReturn(testCertificateDto);

        // When
        CertificateDto result = certificateService.updateCertificate(1L, updateRequest);

        // Then
        assertThat(result).isNotNull();
        verify(certificateRepository).findById(1L);
        verify(certificateRepository).save(any(Certificate.class));
    }

    @Test
    @DisplayName("UpdateCertificate should throw exception when certificate not found")
    void testUpdateCertificateNotFound() {
        // Given
        when(certificateRepository.findById(999L)).thenReturn(Optional.empty());

        // When/Then
        assertThatThrownBy(() -> certificateService.updateCertificate(999L, testCertificateRequest))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Certificate not found");
        verify(certificateRepository).findById(999L);
        verify(certificateRepository, never()).save(any());
    }

    @Test
    @DisplayName("DeleteCertificate should delete certificate")
    void testDeleteCertificate() {
        // Given
        when(certificateRepository.findById(1L)).thenReturn(Optional.of(testCertificate));
        doNothing().when(certificateRepository).delete(testCertificate);

        // When
        certificateService.deleteCertificate(1L);

        // Then
        verify(certificateRepository).findById(1L);
        verify(certificateRepository).delete(testCertificate);
    }

    @Test
    @DisplayName("DeleteCertificate should throw exception when certificate not found")
    void testDeleteCertificateNotFound() {
        // Given
        when(certificateRepository.findById(999L)).thenReturn(Optional.empty());

        // When/Then
        assertThatThrownBy(() -> certificateService.deleteCertificate(999L))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Certificate not found");
        verify(certificateRepository).findById(999L);
        verify(certificateRepository, never()).delete(any());
    }
}

