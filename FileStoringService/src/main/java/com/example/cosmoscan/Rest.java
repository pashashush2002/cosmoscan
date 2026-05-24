package com.example.cosmoscan;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class Rest {
    private final CosmoscanService cosmoscanService;
    private final RestClient analysisClient;

    @PostMapping(value = "/works", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    ResponseEntity<Long> addWork(@RequestPart String studentFIO, @RequestPart LocalDateTime sendedAt, @RequestPart MultipartFile file, @RequestPart String filename) {
        Long id = 0L;
        try {
            WorkParam param = new WorkParam(studentFIO, sendedAt, file, filename);
            cosmoscanService.saveWorkFile(filename, param.getFile());
            id = cosmoscanService.addWork(param);
            SendWorkParam sendParam = new SendWorkParam(filename, file.getSize());
            ResponseEntity<Void> entity = analysisClient.post()
                    .uri("/works/{id}/reports", id)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(sendParam)
                    .retrieve()
                    .toBodilessEntity();
            if (entity.getStatusCode() != HttpStatusCode.valueOf(200)) {
                throw new RuntimeException("Что-то пошло не так");
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
            return ResponseEntity.status(500).build();
        }
        return ResponseEntity.ok(id);
    }

    @GetMapping(value = "/works/{id}", produces = MediaType.MULTIPART_FORM_DATA_VALUE)
    ResponseEntity<WorkParam> getWork(@PathVariable Long id) {
        Work work = cosmoscanService.findWork(id);
        if (work == null) {
            return ResponseEntity.status(500).build();
        }
        WorkParam param = new WorkParam(work.getStudentFIO(), work.getSendedAt(),
                cosmoscanService.loadWorkFile(work.getFilename()), work.getFilename());
        return ResponseEntity.ok(param);
    }
}
