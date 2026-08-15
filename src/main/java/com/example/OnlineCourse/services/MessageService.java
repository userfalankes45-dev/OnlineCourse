package com.example.OnlineCourse.services;

import com.example.OnlineCourse.dtos.message.ContactFormDto;
import com.example.OnlineCourse.dtos.message.MessageDashboardDto;

import java.util.List;

public interface MessageService {
    List<MessageDashboardDto> getAllMessages();
    List<MessageDashboardDto> getUnreadMessages();
    List<MessageDashboardDto> getArchivedMessages();
    MessageDashboardDto getMessageById(Long id);
    long countUnread();
    boolean replyMessage(Long id,String reply);
    boolean archiveMessage(Long id);
    boolean deleteMessage(Long id);
    void saveMessage(ContactFormDto contactFormDto);
}
