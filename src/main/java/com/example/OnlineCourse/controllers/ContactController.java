package com.example.OnlineCourse.controllers;

import com.example.OnlineCourse.dtos.message.ContactFormDto;
import com.example.OnlineCourse.models.ContactInfo;
import com.example.OnlineCourse.repository.ContactInfoRepository;
import com.example.OnlineCourse.services.MessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
public class ContactController {

    private final MessageService messageService;
    private final ContactInfoRepository contactInfoRepository;

    @GetMapping("/contact")
    public String contact(Model model) {
        ContactInfo contactInfo = contactInfoRepository.findById(1L).orElse(new ContactInfo());
        model.addAttribute("contactInfo", contactInfo);
        return "contact";
    }

    @PostMapping("/send")
    public String sendMessage(@ModelAttribute ContactFormDto contactFormDto, RedirectAttributes redirectAttributes) {
        messageService.saveMessage(contactFormDto);
        redirectAttributes.addFlashAttribute("successMessage", "Mesajınız uğurla göndərildi!");
        return "redirect:/contact";
    }
}