package com.example.cosmoscan;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@RequiredArgsConstructor
public class SendWorkParam {
    @Getter
    private final String filename;

    @Getter
    private final Long MB;
}
