package com.streamly.backend.service;

public interface AlbumTagFacade {
    void deleteTag(Long tagId);
    void removeTagFromAllAlbums(Long tagId);
}
