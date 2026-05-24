package com.example.cosmoscan;

import lombok.RequiredArgsConstructor;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;

@RequiredArgsConstructor
public class Report {
    private final Status status;

    private final boolean rightExtension;

    private final boolean less10MB;

    public String parseToFile(Long fileID) throws IOException {
        String toFile = "Статус: ";
        if (status == Status.ACCEPTED) {
            toFile += "принят\n";
        }
        else {
            toFile += "требует доработки\n";
        }
        if (!rightExtension) {
            toFile += "Неверный формат файла\n";
        }
        if (!less10MB) {
            toFile += "Размер файла больше 10 МБ\n";
        }

        String filename = File.separator + "reports" + File.separator + fileID.toString();

        Files.createDirectories(Path.of(System.getProperty("user.dir") + filename));
        filename += File.separator + LocalDateTime.now() + ".txt";
        filename = filename.replaceAll(":", ".");
        Files.createFile(Path.of(System.getProperty("user.dir") + filename));
        FileWriter file = new FileWriter(System.getProperty("user.dir") + filename);
        file.write(toFile);
        file.close();

        return filename;
    }
}
