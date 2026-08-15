package com.example.OnlineCourse.controllers.dashboard;

import com.example.OnlineCourse.dtos.teacher.TeacherCreateDto;
import com.example.OnlineCourse.dtos.teacher.TeacherDashboardDto;
import com.example.OnlineCourse.dtos.teacher.TeacherUpdateDto;
import com.example.OnlineCourse.services.TeacherService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;


@Controller
@RequiredArgsConstructor
@RequestMapping("/dashboard/teachers")
public class TeacherAdminController {

    private final TeacherService teacherService;


    @GetMapping
    public String getAll(Model model){
        List<TeacherDashboardDto> teacherDashboardDtoList=teacherService.getDashboardTeachers();
        model.addAttribute("teachers",teacherDashboardDtoList);
        return "admin/teacher/index.html";
    }
    @GetMapping("/create")
    public String createTeacher(Model model){
        model.addAttribute("teacher",new TeacherCreateDto());
        return "admin/teacher/create.html";
    }

    @PostMapping("/create")
    public String createTeacher(TeacherCreateDto teacherCreate){
        teacherService.createTeacher(teacherCreate);

        return "redirect:/dashboard/teachers";
    }
    @GetMapping("/update/{id}")
    public String update(@PathVariable Long id, Model model){
        TeacherUpdateDto teacherUpdateDto=teacherService.getUpdatedTeacher(id);
        model.addAttribute("teacher",teacherUpdateDto);
        return "admin/teacher/update.html";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id, TeacherUpdateDto teacherUpdate){
        teacherService.updateTeacher(id,teacherUpdate);

        return "redirect:/dashboard/teachers";
    }
    @GetMapping("/{id}")
    public String getTeacherDetails(@PathVariable Long id, Model model){
        model.addAttribute("teacher",teacherService.getTeacherById(id));
        return "admin/teacher/view.html";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id){
        teacherService.deleteTeacher(id);
        return "redirect:/dashboard/teachers";
    }
}


