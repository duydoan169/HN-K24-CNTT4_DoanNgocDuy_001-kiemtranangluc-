package org.example.kiemtranangluc.service;

import org.example.kiemtranangluc.dto.ArtworkDTO;
import org.example.kiemtranangluc.model.Artwork;

import java.util.List;

public interface IArtworkService {
    public List<Artwork> getAll();

    public void addArtwork(ArtworkDTO dto);

    public Artwork getArtworkById(Long id);

    public void updateArtwork(ArtworkDTO dto, Long id);

    public void deleteArtwork(Long id);

    public List<Artwork> searchArtwork(String search);
}
