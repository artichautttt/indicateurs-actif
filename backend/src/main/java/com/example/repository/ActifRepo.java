package com.example.repository;

import com.example.model.Actif;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ActifRepo extends JpaRepository<Actif, Long> {
}