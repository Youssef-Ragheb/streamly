package com.streamly.backend.repository;

import com.streamly.backend.entity.MediaDownload;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MediaDownloadRepository extends JpaRepository<MediaDownload, Long> {

    // Custom query methods can be defined here if needed
    // For example, to find downloads by user ID or media ID
    // List<MediaDownload> findByUserId(Long userId);
    // List<MediaDownload> findByMediaId(Long mediaId);
}
