package com.example.OnlineCourse.controllers.dashboard;

import com.example.OnlineCourse.dtos.attendance.AttendanceCreateDto;
import com.example.OnlineCourse.models.User;
import com.example.OnlineCourse.services.AttendanceService;
import com.example.OnlineCourse.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@Controller
@RequestMapping("/dashboard/attendances")
@RequiredArgsConstructor
public class AttendanceAdminController {

    private final AttendanceService attendanceService;
    private final UserService userService;

    @GetMapping
    public String attendances(Principal principal, Model model) {
        boolean isAdmin = isAdmin(principal);

        model.addAttribute("attendances", attendanceService.getDashboardAttendances(principal.getName(), isAdmin));

        return "admin/attendance/index.html";
    }

    @GetMapping("/create")
    public String createForm(@RequestParam(required = false) Long courseId, Principal principal, Model model) {
        boolean isAdmin = isAdmin(principal);

        model.addAttribute("courses", attendanceService.getCoursesForAttendance(principal.getName(), isAdmin));
        model.addAttribute("students", courseId != null ? attendanceService.getEnrolledStudents(courseId) : java.util.List.of());
        model.addAttribute("selectedCourseId", courseId);
        model.addAttribute("attendance", new AttendanceCreateDto());

        return "admin/attendance/create.html";
    }

    @PostMapping("/create")
    public String create(AttendanceCreateDto attendanceCreateDto) {
        attendanceService.createAttendance(attendanceCreateDto);
        return "redirect:/dashboard/attendances";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        attendanceService.deleteAttendance(id);
        return "redirect:/dashboard/attendances";
    }

    private boolean isAdmin(Principal principal) {
        User currentUser = userService.getUserByEmail(principal.getName());
        return currentUser.getRoles().stream()
                .anyMatch(role -> role.getName().equals("ROLE_ADMIN"));
    }
}