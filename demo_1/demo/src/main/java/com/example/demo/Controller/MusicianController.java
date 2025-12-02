package com.example.demo.Controller;

import com.example.demo.api.model.CreateMusicianRequest;
import com.example.demo.entity.Musician;
import com.example.demo.service.MusicianService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/musicians")
public class MusicianController {
    private final MusicianService musicianService;

    public MusicianController(MusicianService musicianService) {
        this.musicianService = musicianService;
    }

    @PostMapping
    public Musician createMusician(@RequestBody CreateMusicianRequest request) {
        return musicianService.createMusician(request);
    }
}
