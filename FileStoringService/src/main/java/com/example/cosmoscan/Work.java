package com.example.cosmoscan;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "works")
@RequiredArgsConstructor
public class Work {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Getter
    private Long id;
    @Getter
    private final String studentFIO; // Затем Student student;
    @Getter
    private final LocalDateTime sendedAt;
    @Getter
    private final String filename;
}
