package com.example.OnlineCourse.dtos.message;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MessageDashboardDto {
    private Long id;
    private String senderName;
    private String senderEmail;
    private String senderPhone;
    private String subject;
    private String content;
    private Date date;
    private boolean read;
    private boolean archived;
    private String adminReply;
    private Date replyDate;
}
