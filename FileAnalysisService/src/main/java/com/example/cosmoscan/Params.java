package com.example.cosmoscan;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class Params {
    @Getter
    private final String filename;
    @Getter
    private final Long MB;
}
