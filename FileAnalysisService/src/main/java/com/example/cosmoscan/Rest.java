package com.example.cosmoscan;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class Rest {
    private final AnalysisService service;

    @PostMapping("/works/{id}/reports")
    public ResponseEntity<Void> addReport(@RequestBody Params params, @PathVariable Long id) {
        try {
            service.addReport(params, id);
            return ResponseEntity.ok().build();
        }
        catch (IOException e){
            System.err.println("Ошибка записи файла: " + e.getMessage());
            return ResponseEntity.status(500).build();
        }
    }

    @GetMapping("/works/{id}/reports")
    public ResponseEntity<String> getReports(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(service.getReports(id));
        }
        catch (IOException e) {
            System.err.println(e.getMessage());
            return ResponseEntity.status(500).build();
        }
    }
}
