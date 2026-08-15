package com.example.OnlineCourse.controllers;

import com.example.OnlineCourse.dtos.videolesson.VideoLessonPublicDto;
import com.example.OnlineCourse.models.User;
import com.example.OnlineCourse.repository.UserRepository;
import com.example.OnlineCourse.services.VideoLessonService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.security.Principal;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class VideoLessonsController {

    private final VideoLessonService videoLessonService;
    private final UserRepository userRepository;

    @GetMapping("/video-lessons")
    public String videoLessons(Model model, Principal principal) {

        boolean isVipUser = false;

        if (principal != null) {
            User user = userRepository.findByEmail(principal.getName());
            isVipUser = user != null && Boolean.TRUE.equals(user.getVipStatus());
        }

        List<VideoLessonPublicDto> lessons = videoLessonService.getPublicVideoLessons(isVipUser);

        model.addAttribute("lessons", lessons);
        model.addAttribute("isVipUser", isVipUser);

        return "videoLesson.html";
    }
}