package com.example.cosmoscan;

import org.apache.catalina.webresources.FileResource;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.Assert;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClient;

import java.io.File;
import java.io.InputStreamReader;

@SpringBootTest
public class CosmoscanApplicationTests {
    private final RestClient client = RestClient.builder()
            .baseUrl("http://localhost:8080/api").build();

    Long id;

	@Test
	public void createReport () {
        File file = new File("test.txt");
        String studentFIO = "Test";
        MultiValueMap<String, Object> map = new LinkedMultiValueMap<>();
        FileSystemResource resource = new FileSystemResource(file);
        map.add("studentFIO", studentFIO);
        map.add("file", resource);
        ResponseEntity<Long> entity = client.post()
                .uri("/works")
                .contentType(MediaType.MULTIPART_FORM_DATA)
                .body(map)
                .retrieve()
                .toEntity(Long.class);
        id = entity.getBody();
        Assert.isTrue(HttpStatus.OK == entity.getStatusCode(), "Статус");
	}

    @Test
    public void getReport() {
        ResponseEntity<String> entity = client.get()
                .uri("/works/{id}/reports", id)
                .retrieve()
                .toEntity(String.class);
        Assert.isTrue(HttpStatus.OK == entity.getStatusCode(), "Статус");
    }
}
