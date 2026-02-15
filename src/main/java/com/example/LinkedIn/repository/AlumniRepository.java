package com.example.LinkedIn.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.LinkedIn.Entity.Alumni;

public interface AlumniRepository extends JpaRepository<Alumni, Long> {
}
