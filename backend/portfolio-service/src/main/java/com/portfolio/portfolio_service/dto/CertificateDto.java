package com.portfolio.portfolio_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CertificateDto {
    private Long id;
    private String name;
    private String issuer;
    private String date;
    private String badge;
    private String category;
    // credentialUrl not in frontend, kept in entity for admin use only
}

