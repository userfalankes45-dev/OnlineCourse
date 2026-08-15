package com.example.OnlineCourse.controllers.dashboard;

import com.example.OnlineCourse.dtos.videolesson.VideoLessonCreateDto;
import com.example.OnlineCourse.dtos.videolesson.VideoLessonDashboardDto;
import com.example.OnlineCourse.dtos.videolesson.VideoLessonUpdateDto;
import com.example.OnlineCourse.models.Course;
import com.example.OnlineCourse.models.User;
import com.example.OnlineCourse.repository.CourseRepository;
import com.example.OnlineCourse.repository.UserRepository;
import com.example.OnlineCourse.services.VideoLessonService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/dashboard/video-lessons")
@RequiredArgsConstructor
public class VideoLessonAdminController {

    private final VideoLessonService videoLessonService;
    private final CourseRepository courseRepository;
    private final UserRepository userRepository;

    @GetMapping
    public String getAll(Model model, Authentication authentication) {
        boolean isAdmin = isAdmin(authentication);
        List<VideoLessonDashboardDto> lessons = isAdmin
                ? videoLessonService.getDashboardVideoLessons()
                : videoLessonService.getDashboardVideoLessonsByTeacher(currentUser(authentication));

        model.addAttribute("lessons", lessons);
        return "admin/video-lesson/index.html";
    }

    @GetMapping("/create")
    public String getCreateForm(Model model, Authentication authentication) {
        model.addAttribute("videoLesson", new VideoLessonCreateDto());
        model.addAttribute("courses", getAllowedCourses(authentication));
        return "admin/video-lesson/create.html";
    }

    @PostMapping("/create")
    public String create(VideoLessonCreateDto dto) {
        videoLessonService.createVideoLesson(dto);
        return "redirect:/dashboard/video-lessons";
    }

    @GetMapping("/update/{id}")
    public String getUpdateForm(@PathVariable Long id, Model model, Authentication authentication) {
        model.addAttribute("videoLesson", videoLessonService.getVideoLessonById(id));
        model.addAttribute("courses", getAllowedCourses(authentication));
        return "admin/video-lesson/update.html";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id, VideoLessonUpdateDto dto) {
        videoLessonService.updateVideoLesson(id, dto);
        return "redirect:/dashboard/video-lessons";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        videoLessonService.deleteVideoLessonById(id);
        return "redirect:/dashboard/video-lessons";
    }

    private boolean isAdmin(Authentication authentication) {
        return authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
    }

    private User currentUser(Authentication authentication) {
        return userRepository.findByEmail(authentication.getName());
    }

    private List<Course> getAllowedCourses(Authentication authentication) {
        if (isAdmin(authentication)) {
            return courseRepository.findAll();
        }
        return courseRepository.findByTeacher(currentUser(authentication));
    }
}