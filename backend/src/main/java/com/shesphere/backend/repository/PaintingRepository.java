package com.shesphere.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.shesphere.backend.entity.Painting;

public interface PaintingRepository extends JpaRepository<Painting, Long> {
}
