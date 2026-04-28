package org.example.kiemtranangluc.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.kiemtranangluc.dto.ArtworkDTO;
import org.example.kiemtranangluc.model.Artwork;
import org.example.kiemtranangluc.repository.ArtworkRepository;
import org.example.kiemtranangluc.service.IArtworkService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ArtworkServiceImpl implements IArtworkService {
    private final ArtworkRepository artworkRepository;

    @Override
    public List<Artwork> getAll() {
        return artworkRepository.findAll();
    }

    @Override
    public void addArtwork(ArtworkDTO dto) {
        Artwork newArt = new Artwork();
        newArt.setArtist(dto.getArtist());
        newArt.setTitle(dto.getTitle());
        newArt.setDate(dto.getDate());
        artworkRepository.save(newArt);
    }

    @Override
    public Artwork getArtworkById(Long id) {
        return artworkRepository.getArtworkById(id);
    }

    @Override
    public void updateArtwork(ArtworkDTO dto, Long id) {
        Artwork newArt = new Artwork();
        newArt.setId(id);
        newArt.setArtist(dto.getArtist());
        newArt.setTitle(dto.getTitle());
        newArt.setDate(dto.getDate());
        artworkRepository.save(newArt);
    }

    @Override
    public void deleteArtwork(Long id) {
        artworkRepository.deleteById(id);
    }

    @Override
    public List<Artwork> searchArtwork(String search) {
        return artworkRepository.searchArtworksByTitleContaining(search);
    }
}
