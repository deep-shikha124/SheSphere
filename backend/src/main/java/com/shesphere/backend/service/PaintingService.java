package com.shesphere.backend.service;

import com.shesphere.backend.entity.Painting;
import com.shesphere.backend.repository.PaintingRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PaintingService {

    private final PaintingRepository repo;

    public PaintingService(PaintingRepository repo) {
        this.repo = repo;
    }

    public Painting save(Painting p) {
        return repo.save(p);
    }

    public List<Painting> getAll() {
        return repo.findAll();
    }
}
