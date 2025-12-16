package com.portfolio.leads_service.service;

import com.portfolio.leads_service.dto.LeadDto;
import com.portfolio.leads_service.dto.LeadRequest;
import com.portfolio.leads_service.dto.StatusUpdateRequest;
import com.portfolio.leads_service.entity.Lead;
import com.portfolio.leads_service.entity.LeadStatus;
import com.portfolio.leads_service.repository.LeadRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("LeadService Unit Tests")
class LeadServiceTest {

    @Mock
    private LeadRepository leadRepository;

    @Mock
    private RabbitMQProducer rabbitMQProducer;

    @InjectMocks
    private LeadService leadService;

    private Lead testLead;
    private LeadRequest leadRequest;

    @BeforeEach
    void setUp() {
        testLead = new Lead();
        testLead.setId(1L);
        testLead.setName("John Doe");
        testLead.setEmail("john@example.com");
        testLead.setPhone("+1234567890");
        testLead.setMessage("Interested in your services");
        testLead.setSource("website");
        testLead.setStatus(LeadStatus.NEW);
        testLead.setCreatedAt(LocalDateTime.now());
        testLead.setUpdatedAt(LocalDateTime.now());

        leadRequest = new LeadRequest();
        leadRequest.setName("John Doe");
        leadRequest.setEmail("john@example.com");
        leadRequest.setPhone("+1234567890");
        leadRequest.setMessage("Interested in your services");
        leadRequest.setSource("website");
    }

    @Test
    @DisplayName("CreateLead should create and return lead with NEW status")
    void testCreateLeadSuccess() {
        // Given
        Lead savedLead = new Lead();
        savedLead.setId(1L);
        savedLead.setName(leadRequest.getName());
        savedLead.setEmail(leadRequest.getEmail());
        savedLead.setPhone(leadRequest.getPhone());
        savedLead.setMessage(leadRequest.getMessage());
        savedLead.setSource(leadRequest.getSource());
        savedLead.setStatus(LeadStatus.NEW);

        when(leadRepository.save(any(Lead.class))).thenReturn(savedLead);

        // When
        LeadDto result = leadService.createLead(leadRequest);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo("John Doe");
        assertThat(result.getEmail()).isEqualTo("john@example.com");
        assertThat(result.getStatus()).isEqualTo(LeadStatus.NEW);
        verify(leadRepository).save(any(Lead.class));
        verify(rabbitMQProducer).publishLeadCreated(savedLead);
    }

    @Test
    @DisplayName("CreateLead should use default source 'website' when source is null")
    void testCreateLeadWithNullSource() {
        // Given
        leadRequest.setSource(null);
        Lead savedLead = new Lead();
        savedLead.setId(1L);
        savedLead.setName(leadRequest.getName());
        savedLead.setEmail(leadRequest.getEmail());
        savedLead.setSource("website");
        savedLead.setStatus(LeadStatus.NEW);

        when(leadRepository.save(any(Lead.class))).thenReturn(savedLead);

        // When
        LeadDto result = leadService.createLead(leadRequest);

        // Then
        assertThat(result).isNotNull();
        verify(leadRepository).save(argThat(lead -> "website".equals(lead.getSource())));
    }

    @Test
    @DisplayName("GetAllLeads should return all leads when status is null")
    void testGetAllLeadsWithoutStatus() {
        // Given
        Pageable pageable = PageRequest.of(0, 10);
        Page<Lead> leadPage = new PageImpl<>(Arrays.asList(testLead), pageable, 1);
        when(leadRepository.findAll(pageable)).thenReturn(leadPage);

        // When
        Page<LeadDto> result = leadService.getAllLeads(null, pageable);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.getContent()).hasSize(1);
        assertThat(result.getContent().get(0).getName()).isEqualTo("John Doe");
        verify(leadRepository).findAll(pageable);
        verify(leadRepository, never()).findByStatus(any(), any());
    }

    @Test
    @DisplayName("GetAllLeads should return filtered leads when status is provided")
    void testGetAllLeadsWithStatus() {
        // Given
        Pageable pageable = PageRequest.of(0, 10);
        Page<Lead> leadPage = new PageImpl<>(Arrays.asList(testLead), pageable, 1);
        when(leadRepository.findByStatus(LeadStatus.NEW, pageable)).thenReturn(leadPage);

        // When
        Page<LeadDto> result = leadService.getAllLeads(LeadStatus.NEW, pageable);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.getContent()).hasSize(1);
        verify(leadRepository).findByStatus(LeadStatus.NEW, pageable);
        verify(leadRepository, never()).findAll(any());
    }

    @Test
    @DisplayName("GetLeadById should return lead when found")
    void testGetLeadByIdSuccess() {
        // Given
        when(leadRepository.findById(1L)).thenReturn(Optional.of(testLead));

        // When
        LeadDto result = leadService.getLeadById(1L);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getName()).isEqualTo("John Doe");
        verify(leadRepository).findById(1L);
    }

    @Test
    @DisplayName("GetLeadById should throw exception when lead not found")
    void testGetLeadByIdNotFound() {
        // Given
        when(leadRepository.findById(999L)).thenReturn(Optional.empty());

        // When/Then
        assertThatThrownBy(() -> leadService.getLeadById(999L))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Lead not found");
        verify(leadRepository).findById(999L);
    }

    @Test
    @DisplayName("UpdateLeadStatus should update status when lead found")
    void testUpdateLeadStatusSuccess() {
        // Given
        StatusUpdateRequest statusRequest = new StatusUpdateRequest();
        statusRequest.setStatus(LeadStatus.CONTACTED);

        Lead updatedLead = new Lead();
        updatedLead.setId(1L);
        updatedLead.setName(testLead.getName());
        updatedLead.setEmail(testLead.getEmail());
        updatedLead.setStatus(LeadStatus.CONTACTED);

        when(leadRepository.findById(1L)).thenReturn(Optional.of(testLead));
        when(leadRepository.save(any(Lead.class))).thenReturn(updatedLead);

        // When
        LeadDto result = leadService.updateLeadStatus(1L, statusRequest);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.getStatus()).isEqualTo(LeadStatus.CONTACTED);
        verify(leadRepository).findById(1L);
        verify(leadRepository).save(any(Lead.class));
    }

    @Test
    @DisplayName("UpdateLeadStatus should throw exception when lead not found")
    void testUpdateLeadStatusNotFound() {
        // Given
        StatusUpdateRequest statusRequest = new StatusUpdateRequest();
        statusRequest.setStatus(LeadStatus.CONTACTED);
        when(leadRepository.findById(999L)).thenReturn(Optional.empty());

        // When/Then
        assertThatThrownBy(() -> leadService.updateLeadStatus(999L, statusRequest))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Lead not found");
        verify(leadRepository).findById(999L);
        verify(leadRepository, never()).save(any());
    }

    @Test
    @DisplayName("DeleteLead should delete lead when found")
    void testDeleteLeadSuccess() {
        // Given
        when(leadRepository.findById(1L)).thenReturn(Optional.of(testLead));

        // When
        leadService.deleteLead(1L);

        // Then
        verify(leadRepository).findById(1L);
        verify(leadRepository).delete(testLead);
    }

    @Test
    @DisplayName("DeleteLead should throw exception when lead not found")
    void testDeleteLeadNotFound() {
        // Given
        when(leadRepository.findById(999L)).thenReturn(Optional.empty());

        // When/Then
        assertThatThrownBy(() -> leadService.deleteLead(999L))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Lead not found");
        verify(leadRepository).findById(999L);
        verify(leadRepository, never()).delete(any());
    }
}

