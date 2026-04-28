package org.example.kiemtranangluc.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.kiemtranangluc.dto.ArtworkDTO;
import org.example.kiemtranangluc.model.Artwork;
import org.example.kiemtranangluc.service.IArtworkService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/artwork")
@RequiredArgsConstructor
public class ArtworkController {
    private final IArtworkService artworkService;

    @GetMapping("/list")
    public String artworkList(Model model, @RequestParam(defaultValue = "") String search){
        model.addAttribute("artworks", artworkService.searchArtwork(search));
        model.addAttribute("search", search);
        return "artwork-list";
    }

    @GetMapping("/add")
    public String addPage(Model model){
        model.addAttribute("artwork", new ArtworkDTO());
        model.addAttribute("action", "/artwork/add");
        return "form";
    }

    @PostMapping("/add")
    public String addArtwork(@Valid @ModelAttribute ArtworkDTO dto,
                             BindingResult result, Model model){
        if (result.hasErrors()){
            model.addAttribute("action", "/artwork/add");
            model.addAttribute("artwork", dto);
            return "form";
        }

        artworkService.addArtwork(dto);
        return "redirect:/artwork/list";

    }

    @GetMapping("/update/{id}")
    public String updatePage(Model model, @PathVariable Long id){
        Artwork update = artworkService.getArtworkById(id);
        if (update == null){
            return "redirect:/artwork/list";
        }

        model.addAttribute("artwork", new ArtworkDTO(
                update.getTitle(),
                update.getArtist(),
                update.getDate()
        ));
        model.addAttribute("action", "/artwork/update/" + id);
        return "form";
    }

    @PostMapping("/update/{id}")
    public String updateArtwork(@Valid @ModelAttribute ArtworkDTO dto,
                             BindingResult result, @PathVariable Long id, Model model){
        if (result.hasErrors()){
            model.addAttribute("artwork", dto);
            model.addAttribute("action", "/artwork/update/" + id);
            return "form";
        }

        artworkService.updateArtwork(dto, id);
        return "redirect:/artwork/list";

    }

    @PostMapping("/delete/{id}")
    public String deleteArtwork(@PathVariable Long id){
        Artwork delete = artworkService.getArtworkById(id);

        if (delete == null){
            return "redirect:/artwork/list";

        }

        artworkService.deleteArtwork(id);
        return "redirect:/artwork/list";
    }
}
