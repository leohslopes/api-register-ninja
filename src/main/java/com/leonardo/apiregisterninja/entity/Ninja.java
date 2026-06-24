package com.leonardo.apiregisterninja.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "B_NINJA")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Ninja {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String ranking;

    private Integer age;

    private String village;

    @Lob
    @Column(columnDefinition = "LONGTEXT")
    private String photo;

    private LocalDateTime createDate;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
