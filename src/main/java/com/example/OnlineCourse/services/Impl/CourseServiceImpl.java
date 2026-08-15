package com.example.OnlineCourse.services.Impl;

import com.example.OnlineCourse.dtos.course.CourseCreateDto;
import com.example.OnlineCourse.dtos.course.CourseDashboardDto;
import com.example.OnlineCourse.dtos.course.CourseUpdateDto;
import com.example.OnlineCourse.helpers.SeoHelper;
import com.example.OnlineCourse.models.Category;
import com.example.OnlineCourse.models.Course;
import com.example.OnlineCourse.models.Home;
import com.example.OnlineCourse.models.Student;
import com.example.OnlineCourse.models.User;
import com.example.OnlineCourse.repository.AttendanceRepository;
import com.example.OnlineCourse.repository.CategoryRepository;
import com.example.OnlineCourse.repository.CourseRepository;
import com.example.OnlineCourse.repository.HomeRepository;
import com.example.OnlineCourse.repository.OrderItemRepository;
import com.example.OnlineCourse.repository.OrderRepository;
import com.example.OnlineCourse.repository.StudentRepository;
import com.example.OnlineCourse.repository.UserRepository;
import com.example.OnlineCourse.services.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;
    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;
    private final AttendanceRepository attendanceRepository;
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final StudentRepository studentRepository;
    private final HomeRepository homeRepository;

    @Override
    public boolean createCourse(CourseCreateDto dto) {
        try {
            Course course = new Course();
            course.setName(dto.getName());
            course.setInformation(dto.getInformation());
            course.setPrice(dto.getPrice());
            course.setDiscountPrice(dto.getDiscountPrice());
            course.setLessonCount(dto.getLessonCount());
            course.setTopicCount(dto.getTopicCount());
            course.setTeacherName(dto.getTeacherName());
            course.setStudentCount(dto.getStudentCount());
            course.setRating(dto.getRating());
            course.setIntroVideoUrl(dto.getIntroVideoUrl());
            course.setShortDescription(dto.getShortDescription());
            course.setSlug(SeoHelper.createSeoUrl(dto.getName()));
            course.setQuantity(0);
            course.setDate(new Date());
            course.setActive(dto.getActive());
            course.setLevel(dto.getLevel());
            course.setPassword(dto.getPassword());

            // Category
            if (dto.getCategoryName() != null) {
                Category category = categoryRepository.findByName(dto.getCategoryName());
                course.setCategory(category);
            }

            // Muellim hesabi (dashboard/qaiblar ucun lazimdir)
            if (dto.getTeacherAccountId() != null) {
                User teacherAccount = userRepository.findById(dto.getTeacherAccountId()).orElse(null);
                course.setTeacher(teacherAccount);
            }

            // Image
            MultipartFile file = dto.getImage();
            if (file != null && !file.isEmpty()) {
                course.setImage(saveImage(file));
            }

            courseRepository.save(course);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean updateCourse(Long id, CourseUpdateDto dto) {
        try {
            Course course = courseRepository.findById(id).orElseThrow();
            course.setName(dto.getName());
            course.setPrice(dto.getPrice());
            course.setDiscountPrice(dto.getDiscountPrice());
            course.setTeacherName(dto.getTeacherName());
            course.setRating(dto.getRating());
            course.setIntroVideoUrl(dto.getIntroVideoUrl());
            course.setShortDescription(dto.getShortDescription());
            course.setInformation(dto.getInformation());
            course.setSlug(SeoHelper.createSeoUrl(dto.getName()));
            course.setActive(dto.getActive());
            course.setLevel(dto.getLevel());
            course.setLessonCount(dto.getLessonCount());
            course.setTopicCount(dto.getTopicCount());
            course.setStudentCount(dto.getStudentCount());
            course.setPassword(dto.getPassword());


            if (dto.getCategoryName() != null) {
                Category category = categoryRepository.findByName(dto.getCategoryName());
                course.setCategory(category);
            }


            if (dto.getTeacherAccountId() != null) {
                User teacherAccount = userRepository.findById(dto.getTeacherAccountId()).orElse(null);
                course.setTeacher(teacherAccount);
            }


            MultipartFile file = dto.getImage();
            if (file != null && !file.isEmpty()) {
                course.setImage(saveImage(file));
            }

            courseRepository.save(course);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<CourseDashboardDto> getDashboardCourses() {
        return courseRepository.findAll().stream().map(course -> {
            CourseDashboardDto dto = new CourseDashboardDto();
            dto.setId(course.getId());
            dto.setName(course.getName());
            dto.setPrice(course.getPrice());
            dto.setStudentCount(course.getStudentCount());
            dto.setRating(course.getRating());
            dto.setActive(course.getActive());
            dto.setPassword(course.getPassword());
            dto.setTeacherName(course.getTeacherName());
            dto.setDate(course.getDate());
            dto.setLevel(course.getLevel());
            if (course.getCategory() != null) {
                dto.setCategoryName(course.getCategory().getName());
            }
            return dto;
        }).toList();
    }
    @Override
    public Course getCourseById(long courseId) {
        return courseRepository.findById(courseId).orElseThrow();
    }

    @Override
    public boolean deleteCourseById(long courseId) {
        try {
            Course course = courseRepository.findById(courseId).orElseThrow();

            attendanceRepository.deleteByCourse(course);

            orderItemRepository.deleteByCourse(course);
            orderRepository.deleteByCourse(course);

            List<Student> students = studentRepository.findByCourse(course);
            students.forEach(s -> s.setCourse(null));
            studentRepository.saveAll(students);

            Home home = homeRepository.findById(1L).orElse(null);
            if (home != null && home.getFeaturedCourse() != null
                    && home.getFeaturedCourse().getId().equals(course.getId())) {
                home.setFeaturedCourse(null);
                homeRepository.save(home);
            }

            courseRepository.delete(course);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<Course> getActiveCourses() {
        return courseRepository.findAllByActiveTrue();
    }

    private String saveImage(MultipartFile file) {
        try {
            String uploadDir = "uploads/courses/";
            File folder = new File(uploadDir);
            if (!folder.exists()) {
                folder.mkdirs();
            }

            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            File destination = new File(uploadDir + fileName).getAbsoluteFile();

            file.transferTo(destination);

            return "/uploads/courses/" + fileName;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }




}