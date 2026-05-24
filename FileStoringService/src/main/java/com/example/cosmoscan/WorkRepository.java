package com.example.cosmoscan;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@Repository
public interface WorkRepository extends JpaRepository<Work, Long> {
}
