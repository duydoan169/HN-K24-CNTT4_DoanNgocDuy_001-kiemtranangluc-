package org.example.kiemtranangluc.repository;

import org.example.kiemtranangluc.model.Artwork;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ArtworkRepository extends JpaRepository<Artwork, Long> {
    Artwork getArtworkById(Long id);

    List<Artwork> searchArtworksByTitleContaining(String title);
}
