package com.example.cosmoscan;

import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class Rest {
    private final RestClient storingRestClient;
    private final RestClient analysisRestClient;

    @PostMapping(value = "/works", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    ResponseEntity<Long> addWork(@RequestPart String studentFIO, @RequestPart MultipartFile file) {
        String filename = File.separator + "works" + File.separator + studentFIO;
        LocalDateTime now = LocalDateTime.now();
        filename += "_" + now.toString();
        String extension = file.getOriginalFilename().substring(file.getOriginalFilename().lastIndexOf('.'));
        filename += extension;
        filename = filename.replaceAll(":", ".");
        MultiValueMap<String, Object> map = new LinkedMultiValueMap<>();
        map.add("studentFIO", studentFIO);
        map.add("sendedAt", now);
        map.add("file", file.getResource());
        map.add("filename", filename);
                return ResponseEntity.ok(storingRestClient.post()
                .uri("/works")
                .contentType(MediaType.MULTIPART_FORM_DATA)
                .body(map)
                .retrieve()
                .body(Long.class));
    }
    @GetMapping("works/{work_id}/reports")
    ResponseEntity<String> getReports(@PathVariable Long work_id) {
        return ResponseEntity.ok(analysisRestClient.get()
                .uri("/works/{work_id}/reports", work_id)
                .retrieve()
                .body(String.class));
    }
}
