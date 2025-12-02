package com.example.demo.Controller;


import com.example.demo.api.model.BandCreationRequest;
import com.example.demo.entity.Band;
import com.example.demo.service.BandService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/bands")
public class BandController {
    private final BandService bandService;

    public BandController(BandService bandService) {
        this.bandService = bandService;
    }

    @PostMapping
    public Band createBand(@RequestBody BandCreationRequest request) {
        return bandService.createBand(request);
    }

    @PatchMapping("/{bandId}/musicians")
    public Band addMusiciansToBand(@PathVariable Long bandId, @RequestBody List<Long> musicianIds) {
        return bandService.addMusiciansToBand(bandId, musicianIds);
    }
}
