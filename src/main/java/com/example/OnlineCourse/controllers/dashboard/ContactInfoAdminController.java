package com.example.OnlineCourse.controllers.dashboard;

import com.example.OnlineCourse.models.ContactInfo;
import com.example.OnlineCourse.repository.ContactInfoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequiredArgsConstructor
@RequestMapping("/dashboard/settings/contact")
public class ContactInfoAdminController {

    private final ContactInfoRepository contactInfoRepository;

    @GetMapping
    public String contactSettings(Model model) {
        ContactInfo contactInfo = contactInfoRepository.findById(1L).orElse(new ContactInfo());
        model.addAttribute("contactInfo", contactInfo);
        return "admin/settings/contact";
    }

    @PostMapping
    public String saveContactSettings(@ModelAttribute ContactInfo contactInfo) {
        contactInfo.setId(1L);
        contactInfo.setFacebookUrl(normalizeUrl(contactInfo.getFacebookUrl(), "https://facebook.com/"));
        contactInfo.setTwitterUrl(normalizeUrl(contactInfo.getTwitterUrl(), "https://x.com/"));
        contactInfo.setInstagramUrl(normalizeUrl(contactInfo.getInstagramUrl(), "https://instagram.com/"));
        contactInfo.setLinkedinUrl(normalizeUrl(contactInfo.getLinkedinUrl(), "https://linkedin.com/in/"));
        contactInfoRepository.save(contactInfo);
        return "redirect:/dashboard/settings/contact";
    }

   
    private String normalizeUrl(String value, String baseUrl) {
        if (value == null || value.isBlank()) {
            return null;
        }
        String trimmed = value.trim();
        if (trimmed.startsWith("http://") || trimmed.startsWith("https://")) {
            return trimmed;
        }
        String username = trimmed.replaceFirst("^@", "");
        return baseUrl + username;
    }
}