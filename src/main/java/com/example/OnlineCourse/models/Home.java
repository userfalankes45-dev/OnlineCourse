package com.example.OnlineCourse.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="home")
public class Home {
    @Id
    private Long id=1L;
    @ManyToOne
    private Course featuredCourse;

    @ManyToMany
    @JoinTable(
            name = "home_featured_teachers",
            joinColumns = @JoinColumn(name = "home_id"),
            inverseJoinColumns = @JoinColumn(name = "teacher_id")
    )
    private List<Teacher> featuredTeachers = new ArrayList<>();

}
