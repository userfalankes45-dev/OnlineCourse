package com.example.OnlineCourse.services.Impl;

import com.example.OnlineCourse.dtos.videolesson.VideoLessonCreateDto;
import com.example.OnlineCourse.dtos.videolesson.VideoLessonDashboardDto;
import com.example.OnlineCourse.dtos.videolesson.VideoLessonPublicDto;
import com.example.OnlineCourse.dtos.videolesson.VideoLessonUpdateDto;
import com.example.OnlineCourse.models.Course;
import com.example.OnlineCourse.models.User;
import com.example.OnlineCourse.models.VideoLesson;
import com.example.OnlineCourse.repository.CourseRepository;
import com.example.OnlineCourse.repository.VideoLessonRepository;
import com.example.OnlineCourse.services.VideoLessonService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VideoLessonServiceImpl implements VideoLessonService {

    private final VideoLessonRepository videoLessonRepository;
    private final CourseRepository courseRepository;

    @Override
    public boolean createVideoLesson(VideoLessonCreateDto dto) {
        try {
            VideoLesson lesson = new VideoLesson();
            lesson.setTitle(dto.getTitle());
            lesson.setDescription(dto.getDescription());
            lesson.setOrderIndex(dto.getOrderIndex() != null ? dto.getOrderIndex() : 0);
            lesson.setDate(new Date());
            lesson.setVipOnly(dto.getVipOnly() != null && dto.getVipOnly());

            Course course = courseRepository.findById(dto.getCourseId()).orElseThrow();
            lesson.setCourse(course);

            MultipartFile file = dto.getVideo();
            if (file != null && !file.isEmpty()) {
                lesson.setVideoPath(saveVideo(file));
            }

            videoLessonRepository.save(lesson);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean updateVideoLesson(Long id, VideoLessonUpdateDto dto) {
        try {
            VideoLesson lesson = videoLessonRepository.findById(id).orElseThrow();
            lesson.setTitle(dto.getTitle());
            lesson.setDescription(dto.getDescription());
            if (dto.getOrderIndex() != null) {
                lesson.setOrderIndex(dto.getOrderIndex());
            }
            lesson.setVipOnly(dto.getVipOnly() != null && dto.getVipOnly());

            if (dto.getCourseId() != null) {
                Course course = courseRepository.findById(dto.getCourseId()).orElseThrow();
                lesson.setCourse(course);
            }


            MultipartFile file = dto.getVideo();
            if (file != null && !file.isEmpty()) {
                lesson.setVideoPath(saveVideo(file));
            }

            videoLessonRepository.save(lesson);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean deleteVideoLessonById(Long id) {
        try {
            videoLessonRepository.deleteById(id);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public VideoLesson getVideoLessonById(Long id) {
        return videoLessonRepository.findById(id).orElseThrow();
    }

    @Override
    public List<VideoLessonDashboardDto> getDashboardVideoLessons() {
        return videoLessonRepository.findAll().stream().map(this::toDashboardDto).toList();
    }

    @Override
    public List<VideoLessonDashboardDto> getDashboardVideoLessonsByTeacher(User teacher) {
        List<Course> teacherCourses = courseRepository.findByTeacher(teacher);
        return videoLessonRepository.findAll().stream()
                .filter(l -> l.getCourse() != null && teacherCourses.contains(l.getCourse()))
                .map(this::toDashboardDto)
                .toList();
    }

    @Override
    public List<VideoLessonPublicDto> getPublicVideoLessons(boolean isVipUser) {
        List<VideoLesson> source = isVipUser
                ? videoLessonRepository.findAllByOrderByOrderIndexAsc()
                : videoLessonRepository.findByVipOnlyFalseOrderByOrderIndexAsc();

        return source.stream().map(this::toPublicDto).toList();
    }

    private VideoLessonDashboardDto toDashboardDto(VideoLesson lesson) {
        VideoLessonDashboardDto dto = new VideoLessonDashboardDto();
        dto.setId(lesson.getId());
        dto.setTitle(lesson.getTitle());
        dto.setOrderIndex(lesson.getOrderIndex());
        dto.setVideoPath(lesson.getVideoPath());
        dto.setDate(lesson.getDate());
        dto.setVipOnly(lesson.isVipOnly());
        if (lesson.getCourse() != null) {
            dto.setCourseId(lesson.getCourse().getId());
            dto.setCourseName(lesson.getCourse().getName());
        }
        return dto;
    }

    private VideoLessonPublicDto toPublicDto(VideoLesson lesson) {
        VideoLessonPublicDto dto = new VideoLessonPublicDto();
        dto.setId(lesson.getId());
        dto.setTitle(lesson.getTitle());
        dto.setDescription(lesson.getDescription());
        dto.setVideoPath(lesson.getVideoPath());
        dto.setVipOnly(lesson.isVipOnly());
        if (lesson.getCourse() != null) {
            dto.setCourseName(lesson.getCourse().getName());
        }
        return dto;
    }

    private String saveVideo(MultipartFile file) {
        try {
            String uploadDir = "uploads/videos/";
            File folder = new File(uploadDir);
            if (!folder.exists()) {
                folder.mkdirs();
            }

            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            File destination = new File(uploadDir + fileName).getAbsoluteFile();

            file.transferTo(destination);

            return "/uploads/videos/" + fileName;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}