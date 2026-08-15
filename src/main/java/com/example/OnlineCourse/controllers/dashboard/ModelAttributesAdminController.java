package com.example.OnlineCourse.controllers.dashboard;

import com.example.OnlineCourse.models.ContactInfo;
import com.example.OnlineCourse.models.User;
import com.example.OnlineCourse.repository.ContactInfoRepository;
import com.example.OnlineCourse.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.security.Principal;

@ControllerAdvice
@RequiredArgsConstructor
//email hissesini dinamiklesdirmek ucundu bura

public class ModelAttributesAdminController {
    private final UserService userService;
    private final ContactInfoRepository contactInfoRepository;

    @ModelAttribute("currentUser")
    public User currentUser(Principal principal) {
        if (principal == null) {
            return null;
        }
        return userService.getUserByEmail(principal.getName());
    }


    @ModelAttribute("siteContactInfo")
    public ContactInfo siteContactInfo() {
        return contactInfoRepository.findById(1L).orElse(new ContactInfo());
    }

}