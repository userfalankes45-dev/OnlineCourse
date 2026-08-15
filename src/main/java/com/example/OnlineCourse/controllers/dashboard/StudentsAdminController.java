package com.example.OnlineCourse.controllers.dashboard;


import com.example.OnlineCourse.dtos.student.StudentCreateDto;
import com.example.OnlineCourse.dtos.student.StudentDashboardDto;
import com.example.OnlineCourse.dtos.student.StudentUpdateDto;
import com.example.OnlineCourse.services.CourseService;
import com.example.OnlineCourse.services.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/dashboard/students")
@RequiredArgsConstructor
public class StudentsAdminController {
    private final StudentService studentService;
    private final CourseService courseService;

    @GetMapping
    public String students(@RequestParam(required = false) String keyword,
                           @RequestParam(required = false) String course,
                           @RequestParam(required = false) String status,
                           Model model){
        List<StudentDashboardDto> studentDashboardDtoList = studentService.filterStudents(keyword, course, status);
        model.addAttribute("students", studentDashboardDtoList);
        model.addAttribute("totalStudents", studentService.countAllStudents());
        model.addAttribute("activeStudents", studentService.countActiveStudents());
        model.addAttribute("courses", courseService.getDashboardCourses());
        model.addAttribute("keyword", keyword);
        model.addAttribute("selectedCourse", course);
        model.addAttribute("selectedStatus", status);
        return "admin/students/index.html";
    }

    @GetMapping("/create")
    public String studentsCreate(Model model){
        model.addAttribute("courses",courseService.getDashboardCourses());
        model.addAttribute("student",new StudentDashboardDto());
        return "admin/students/create.html";
    }
    @PostMapping("/create")
    public String studentsCreate(StudentCreateDto studentCreate){
        studentService.createStudent(studentCreate);
        return "redirect:/dashboard/students";
    }
    @GetMapping("/update/{id}")
    public String update(@PathVariable Long id, Model model){
        StudentUpdateDto studentUpdateDto=studentService.getUpdateStudent(id);
        model.addAttribute("courses",courseService.getDashboardCourses());
        model.addAttribute("student",studentUpdateDto);
        return "admin/students/update.html";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id, StudentUpdateDto studentUpdate){
        studentService.updateStudent(id,studentUpdate);

        return "redirect:/dashboard/students";
    }
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id){
        studentService.deleteStudent(id);
        return "redirect:/dashboard/students";
    }
}
