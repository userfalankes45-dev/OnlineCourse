package com.example.OnlineCourse.services.Impl;

import com.example.OnlineCourse.dtos.certificate.CertificateCreateDto;
import com.example.OnlineCourse.dtos.certificate.CertificateDashboardDto;
import com.example.OnlineCourse.dtos.certificate.CertificateUpdateDto;
import com.example.OnlineCourse.dtos.student.StudentDashboardDto;
import com.example.OnlineCourse.models.Certificate;
import com.example.OnlineCourse.models.Course;
import com.example.OnlineCourse.models.Student;
import com.example.OnlineCourse.models.Teacher;
import com.example.OnlineCourse.repository.CertificateRepository;
import com.example.OnlineCourse.repository.CourseRepository;
import com.example.OnlineCourse.repository.StudentRepository;
import com.example.OnlineCourse.services.CertificateService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CertificateServiceImpl implements CertificateService {
    private final CertificateRepository certificateRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final ModelMapper modelMapper;
    @Override
    public boolean createCertificate(CertificateCreateDto certificateCreate) {
        try {

            Student student = studentRepository.findById(certificateCreate.getStudentId()).orElseThrow();
            Course course = courseRepository.findById(certificateCreate.getCourseId()).orElseThrow();
            Certificate certificate = new Certificate();
            certificate.setCertificateNumber(certificateCreate.getCertificateNumber());
            certificate.setStudentId(certificateCreate.getStudentId());
            certificate.setIssueDate(certificateCreate.getIssueDate());
            certificate.setScore(certificateCreate.getScore());
            certificate.setCourseName(course.getName());
            certificate.setStudentName(student.getName());
            certificate.setStudentSurname(student.getSurname());
            certificateRepository.save(certificate);
            return true;
        }catch (Exception e){
            e.printStackTrace();
            return false;
        }

    }

    @Override
    public boolean updateCertificate(Long id, CertificateUpdateDto certificateUpdate) {

        try {

            Certificate certificate=certificateRepository.findById(id).orElseThrow();
            certificate.setStudentName(certificateUpdate.getStudentName());
            certificate.setStudentId(certificate.getStudentId());
            certificate.setIssueDate(certificateUpdate.getIssueDate());
            certificate.setScore(certificateUpdate.getScore());
            certificate.setCourseName(certificateUpdate.getCourseName());
            certificate.setCourseId(certificate.getCourseId());
            certificateRepository.save(certificate);
            return true;
        }catch (Exception e){
            return false;
        }
    }

    @Override
    public CertificateUpdateDto getUpdateCertificate(Long id) {
        Certificate certificate=certificateRepository.findById(id).orElseThrow();
        CertificateUpdateDto certificateUpdateDto=modelMapper.map(certificate,CertificateUpdateDto.class);
        return certificateUpdateDto;
    }

    @Override
    public List<CertificateDashboardDto> getCertificates() {
        List<Certificate> certificates = certificateRepository.findAll();
        if (certificates.isEmpty()) {
            return List.of();
        }
        List<CertificateDashboardDto> certificateDashboardDtoList =certificates.stream().map(certificate -> modelMapper.map(certificate, CertificateDashboardDto.class)).toList();
        return certificateDashboardDtoList;
    }

    @Override
    public boolean deleteCertificate(Long id) {
        try {
            Certificate certificate=certificateRepository.findById(id).orElseThrow();
            certificate.setActive(false);
            certificateRepository.deleteById(id);
            return true;
        }catch (Exception e){
            return false;
        }

    }
}
