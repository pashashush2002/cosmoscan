package com.example.cosmoscan;

import org.springframework.stereotype.Service;

@Service
public class WorkFactory {
    Work createWork(WorkParam param) {
        return new Work(param.getStudentFIO(), param.getSendedAt(), param.getFilename());
    }
}
