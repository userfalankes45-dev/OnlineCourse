package com.example.OnlineCourse.repository;

import com.example.OnlineCourse.models.Message;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MessageRepository extends JpaRepository<Message, Long> {
    List<Message>findAllByArchivedFalse();
    List<Message> findAllByArchivedTrue();
    List<Message>findAllByReadFalseAndArchivedFalse();
    long countByReadFalseAndArchivedFalse();
}
