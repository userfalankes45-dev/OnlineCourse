package com.example.OnlineCourse.services.Impl;

import com.example.OnlineCourse.dtos.message.ContactFormDto;
import com.example.OnlineCourse.dtos.message.MessageDashboardDto;
import com.example.OnlineCourse.models.Message;
import com.example.OnlineCourse.repository.MessageRepository;
import com.example.OnlineCourse.services.EmailService;
import com.example.OnlineCourse.services.MessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MessageServiceImpl implements MessageService {


    private final EmailService emailService;

    private final MessageRepository messageRepository;

    private MessageDashboardDto toDto(Message message) {
        MessageDashboardDto dto = new MessageDashboardDto();
        dto.setId(message.getId());
        dto.setSenderName(message.getSenderName());
        dto.setSenderEmail(message.getSenderEmail());
        dto.setSenderPhone(message.getSenderPhone());
        dto.setSubject(message.getSubject());
        dto.setContent(message.getContent());
        dto.setDate(message.getDate());
        dto.setRead(message.isRead());
        dto.setArchived(message.isArchived());
        dto.setAdminReply(message.getAdminReply());
        dto.setReplyDate(message.getReplyDate());
        return dto;
    }

    @Override
    public List<MessageDashboardDto> getAllMessages() {
        return messageRepository.findAllByArchivedFalse().stream().map(this::toDto).toList();

    }

    @Override
    public List<MessageDashboardDto> getUnreadMessages() {
        return messageRepository.findAllByReadFalseAndArchivedFalse()
                .stream()
                .map(this::toDto)
                .toList();
    }

    @Override
    public List<MessageDashboardDto> getArchivedMessages() {
        return messageRepository.findAllByArchivedTrue()
                .stream()
                .map(this::toDto)
                .toList();
    }

    @Override
    public MessageDashboardDto getMessageById(Long id) {
        Message message = messageRepository.findById(id).orElseThrow();

        if (!message.isRead()) {
            message.setRead(true);
            messageRepository.save(message);
        }

        return toDto(message);
    }

    @Override
    public long countUnread() {
        return messageRepository.countByReadFalseAndArchivedFalse();
    }

    @Override
    public boolean replyMessage(Long id, String reply) {
        try {
            Message message = messageRepository.findById(id).orElseThrow();
            message.setAdminReply(reply);
            message.setReplyDate(new Date());
            messageRepository.save(message);

            if (message.getSenderEmail() != null) {
                emailService.sendMessageReply(
                        message.getSenderEmail(),
                        message.getSenderName(),
                        message.getSubject(),
                        reply
                );
            }

            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public boolean archiveMessage(Long id) {
        try {
            Message message = messageRepository.findById(id).orElseThrow();
            message.setArchived(true);
            messageRepository.save(message);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public boolean deleteMessage(Long id) {
        try {
            messageRepository.deleteById(id);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public void saveMessage(ContactFormDto contactFormDto) {
        Message message = new Message();
        message.setSenderName(contactFormDto.getName());
        message.setSenderEmail(contactFormDto.getEmail());
        message.setSubject(contactFormDto.getSubject());
        message.setContent(contactFormDto.getMessage());
        message.setDate(new Date());
        message.setRead(false);
        messageRepository.save(message);
    }
}

