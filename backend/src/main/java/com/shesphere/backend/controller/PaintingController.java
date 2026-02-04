package com.shesphere.backend.controller;

import com.shesphere.backend.entity.Painting;
import com.shesphere.backend.repository.PaintingRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/paintings")
public class PaintingController {

    private final PaintingRepository repository;

    public PaintingController(PaintingRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public Painting createPainting(@RequestBody Painting painting) {
        return repository.save(painting);
    }

    @GetMapping
    public List<Painting> getAllPaintings() {
        return repository.findAll();
    }
}
