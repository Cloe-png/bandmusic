package com.example.demo.repository.model;

import com.example.demo.entity.Band;
import com.example.demo.entity.Musician;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface MusicianRepository extends JpaRepository<Musician, Long> {
    @Query("SELECT b FROM Band b JOIN b.musicians m WHERE m.id = ?1")
    List<Band> findAllBandsByMusicianId(Long musicianId);
}
