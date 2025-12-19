package com.example.demo.services.student;

import com.example.demo.exceptions.JavaServiceException;
import com.example.demo.exceptions.StudentNotFoundException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
@Slf4j
public class StudentServiceImpl implements StudentService {
    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;

    @Value("${app.url}")
    private String appUrl;

    @Override
    public JsonNode fetchStudent(String id) {
        try {
            String response = restTemplate.getForObject(appUrl + id, String.class);
            return objectMapper.readTree(response);

        } catch (HttpClientErrorException e) {
            if (e.getStatusCode() == HttpStatus.NOT_FOUND) {
                throw new StudentNotFoundException("Student not found");
            }
            throw new JavaServiceException("Backend service returned error", e);
        } catch (Exception e) {
            throw new JavaServiceException("Failed to fetch student data", e);
        }
    }
}