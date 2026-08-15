package com.example.OnlineCourse.controllers.dashboard;

import com.example.OnlineCourse.dtos.certificate.CertificateCreateDto;
import com.example.OnlineCourse.dtos.certificate.CertificateUpdateDto;
import com.example.OnlineCourse.dtos.student.StudentCreateDto;
import com.example.OnlineCourse.dtos.student.StudentUpdateDto;
import com.example.OnlineCourse.services.CertificateService;
import com.example.OnlineCourse.services.CourseService;
import com.example.OnlineCourse.services.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/dashboard/certificates")
@RequiredArgsConstructor
public class CertificateAdminController {
    private  final CertificateService certificateService;
    private final StudentService studentService;
    private final CourseService courseService;

    @GetMapping
    public String certificateAdmin(Model model) {
        model.addAttribute("certificates",certificateService.getCertificates());
        return "admin/certificate/index.html";
    }
    @GetMapping("/create")
    public String certificateCreatePage(Model model) {
        model.addAttribute("students", studentService.getDashboardStudents());
        model.addAttribute("courses", courseService.getDashboardCourses());
        return "admin/certificate/create.html";
    }

    @PostMapping("/create")
    public String certificatecreate(CertificateCreateDto certificateCreate){
        certificateService.createCertificate(certificateCreate);
        return "redirect:/dashboard/certificates";
    }
    @GetMapping("/update/{id}")
    public String update(@PathVariable Long id, Model model){
        CertificateUpdateDto certificateUpdateDto=certificateService.getUpdateCertificate(id);
        model.addAttribute("certificate",certificateUpdateDto);
        return "admin/certificate/update.html";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id, CertificateUpdateDto certificateUpdate){
        certificateService.updateCertificate(id,certificateUpdate);

        return "redirect:/dashboard/certificates";
    }
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id){
        certificateService.deleteCertificate(id);
        return "redirect:/dashboard/certificates";
    }
}
