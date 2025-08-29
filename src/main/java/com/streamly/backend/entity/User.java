package com.streamly.backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(indexes = @Index(columnList = "email"))
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true)
    private String email;
    @Column(nullable = false, length = 60)
    private String password;
    private String name;
    @Enumerated(EnumType.STRING)
    private Role role;
    @OneToMany(mappedBy = "createdBy", fetch = FetchType.LAZY)
    private List<Album> albums;
    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
    private List<MediaView> mediaViews;

    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
    private List<MediaDownload> mediaDownloads;
}
