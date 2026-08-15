package com.example.OnlineCourse.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "messages")
public class Message {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String senderName;
    private String senderEmail;
    private String senderPhone;
    private String subject;
    @Column(length = 2000)
    private String content;
    private Date date;
    private boolean read;
    private boolean archived;

    @Column(length = 2000)
    private String adminReply;

    private Date replyDate;


}
