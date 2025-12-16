package com.portfolio.leads_service.service;

import com.portfolio.leads_service.entity.Lead;
import com.portfolio.leads_service.entity.LeadStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.test.util.ReflectionTestUtils;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("RabbitMQProducer Unit Tests")
class RabbitMQProducerTest {

    @Mock
    private RabbitTemplate rabbitTemplate;

    @InjectMocks
    private RabbitMQProducer rabbitMQProducer;

    private Lead testLead;

    @BeforeEach
    void setUp() {
        ReflectionTestUtils.setField(rabbitMQProducer, "exchange", "leads.exchange");
        ReflectionTestUtils.setField(rabbitMQProducer, "routingKey", "lead.new");

        testLead = new Lead();
        testLead.setId(1L);
        testLead.setName("John Doe");
        testLead.setEmail("john@example.com");
        testLead.setStatus(LeadStatus.NEW);
    }

    @Test
    @DisplayName("PublishLeadCreated should send message to RabbitMQ")
    void testPublishLeadCreatedSuccess() {
        // When
        rabbitMQProducer.publishLeadCreated(testLead);

        // Then
        verify(rabbitTemplate).convertAndSend("leads.exchange", "lead.new", testLead);
    }

    @Test
    @DisplayName("PublishLeadCreated should handle RabbitMQ exception gracefully")
    void testPublishLeadCreatedException() {
        // Given
        doThrow(new RuntimeException("RabbitMQ connection failed"))
                .when(rabbitTemplate).convertAndSend(anyString(), anyString(), any());

        // When - Should not throw exception
        rabbitMQProducer.publishLeadCreated(testLead);

        // Then - Exception should be caught and logged, but not thrown
        verify(rabbitTemplate).convertAndSend("leads.exchange", "lead.new", testLead);
    }
}

