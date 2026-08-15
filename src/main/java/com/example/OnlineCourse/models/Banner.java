package com.example.OnlineCourse.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="homes")
public class Banner {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String mainTitle;
    private String shortDescription;
    private String photo;
    private String title;   //Online course hissesi ucun
    private int count;      //uzerindeki reqemler ucun
    private String icon;    //Ikon rengi ve classi ucun





}
