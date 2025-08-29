package com.streamly.backend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "media_file")
public class MediaFile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "original_name", nullable = false)
    private String originalName;

    @Column(name = "stored_path", nullable = false)
    private String storedPath;

    @Column(name = "media_file_path", nullable = false) // Missing in your entity
    private String mediaFilePath;

    @Enumerated(EnumType.STRING)
    @Column(name = "media_file_type", nullable = false)
    private MediaFileType mediaFileType;

    @Column(name = "size_immb", nullable = false) // Note: matches DB column name
    private Float sizeInMB;

    @Column(name = "uploaded_at", nullable = false)
    private Instant uploadedAt;

    @Column(name = "download_count")
    private Long downloadCount;

    @Column(name = "views_count")
    private Long viewsCount;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User uploadedBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "album_id", nullable = false)
    private Album album;

    @PrePersist
    protected void onCreate() {
        if (uploadedAt == null) {
            uploadedAt = Instant.now();
        }
        if (mediaFilePath == null) {

            this.mediaFilePath = "/opt/app/uploads/" + this.storedPath;
        }
        if (downloadCount == null) {
            downloadCount = 0L;
        }
        if (viewsCount == null) {
            viewsCount = 0L;
        }
    }
}