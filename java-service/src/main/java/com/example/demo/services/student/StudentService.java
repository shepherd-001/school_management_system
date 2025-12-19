package com.example.demo.services.student;

import com.fasterxml.jackson.databind.JsonNode;

public interface StudentService {
    JsonNode fetchStudent(String id);
}
