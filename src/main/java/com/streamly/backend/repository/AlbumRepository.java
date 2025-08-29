package com.streamly.backend.repository;

import com.streamly.backend.entity.Album;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;

@Repository
public interface AlbumRepository extends JpaRepository<Album, Long> {
    List<Album> findByCreatedAtBeforeOrderByCreatedAtDesc(Instant cursor, Pageable pageable);

    List<Album> findAllByOrderByCreatedAtDesc(Pageable pageable);

    List<Album> findByTitleContainingAndCreatedAtBeforeOrderByCreatedAtDesc(String title, Instant cursor, Pageable pageable);

    List<Album> findByTitleContainingOrderByCreatedAtDesc(String title, Pageable pageable);

    List<Album> findByTagsId(Long tagId);
}
