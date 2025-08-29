package com.streamly.backend.repository;

import com.streamly.backend.entity.MediaView;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MediaViewRepository extends JpaRepository<MediaView, Long> {
    // Additional query methods can be defined here if needed
}
