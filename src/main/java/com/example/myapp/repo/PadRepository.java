package com.example.myapp.repo;

import com.example.myapp.model.Pad;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PadRepository extends JpaRepository<Pad, String> {
}
