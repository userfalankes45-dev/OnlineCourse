package com.example.OnlineCourse.services;

import com.example.OnlineCourse.dtos.certificate.CertificateCreateDto;
import com.example.OnlineCourse.dtos.certificate.CertificateDashboardDto;
import com.example.OnlineCourse.dtos.certificate.CertificateUpdateDto;

import java.util.List;

public interface CertificateService {
    boolean createCertificate(CertificateCreateDto certificateCreate);
    boolean updateCertificate(Long id,CertificateUpdateDto certificateUpdate);
    CertificateUpdateDto getUpdateCertificate(Long id);
    List<CertificateDashboardDto> getCertificates();
    boolean deleteCertificate(Long id);
}
