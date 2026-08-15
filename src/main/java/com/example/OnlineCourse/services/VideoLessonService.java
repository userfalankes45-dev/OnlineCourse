package com.example.OnlineCourse.services;

import com.example.OnlineCourse.dtos.videolesson.VideoLessonCreateDto;
import com.example.OnlineCourse.dtos.videolesson.VideoLessonDashboardDto;
import com.example.OnlineCourse.dtos.videolesson.VideoLessonPublicDto;
import com.example.OnlineCourse.dtos.videolesson.VideoLessonUpdateDto;
import com.example.OnlineCourse.models.User;
import com.example.OnlineCourse.models.VideoLesson;

import java.util.List;

public interface VideoLessonService {
    boolean createVideoLesson(VideoLessonCreateDto dto);
    boolean updateVideoLesson(Long id, VideoLessonUpdateDto dto);
    boolean deleteVideoLessonById(Long id);
    VideoLesson getVideoLessonById(Long id);
    List<VideoLessonDashboardDto> getDashboardVideoLessons();
    List<VideoLessonDashboardDto> getDashboardVideoLessonsByTeacher(User teacher);
    List<VideoLessonPublicDto> getPublicVideoLessons(boolean isVipUser);
}