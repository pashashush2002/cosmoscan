package com.example.cosmoscan;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;

@RequiredArgsConstructor
public class WorkParam {
    @Getter
    private final String studentFIO;
    @Getter
    private final LocalDateTime sendedAt;
    @Getter
    private final MultipartFile file;
    @Getter
    private final String filename;
}
