package com.example.cosmoscan;

import lombok.RequiredArgsConstructor;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;

@Service
@RequiredArgsConstructor
public class CosmoscanService {
    private final WorkRepository repository;
    private final WorkFactory factory;

    public Long addWork(WorkParam param) {
        Work work = factory.createWork(param);
        work = repository.save(work);
        return work.getId();
    }

    public Work findWork(Long id) {
        return repository.findById(id).orElseThrow();
    }

    void saveWorkFile (String filename, MultipartFile file) throws Exception {
//        Files.createFile(Path.of(System.getProperty("user.dir") + filename));
        File newfile = new File(System.getProperty("user.dir") + filename);
        FileOutputStream fout = new FileOutputStream(newfile);
        fout.write(file.getBytes());
        fout.close();
    }

    MultipartFile loadWorkFile (String filename) {
        File file = new File( System.getProperty("user.dir") + filename);
        FileInputStream input;
        try {
            input = new FileInputStream(file);
        }
        catch (FileNotFoundException e) {
            System.err.println(e.getMessage());
            return null;
        }
        // Create a MockMultipartFile object
        try {
            MultipartFile multipartFile = new MockMultipartFile(
                    file.getName(), // Original file name
                    file.getName(), // Name of the file
                    null, // Content type (can be null)
                    input // InputStream containing the file content
            );
            return multipartFile;
        }
        catch (IOException e) {
            System.err.println(e.getMessage());
            return null;
        }
    }
}
