package com.example.demo.controller;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

@RestController
@RequestMapping("/api/v1/students")
public class StudentReportController {

    private final String BACKEND_URL = "http://localhost:5007/api/v1/students/";

    @GetMapping("/{id}/report")
    public ResponseEntity<InputStreamResource> generateReport(@PathVariable String id) {
        try {
            RestTemplate restTemplate = new RestTemplate();
            String url = BACKEND_URL + id;
            String jsonResponse = restTemplate.getForObject(url, String.class);

            ObjectMapper mapper = new ObjectMapper();
            JsonNode student = mapper.readTree(jsonResponse);

            // Create PDF in memory
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            PdfWriter writer = new PdfWriter(baos);
            PdfDocument pdf = new PdfDocument(writer);
            Document document = new Document(pdf);

            document.add(new Paragraph("Student Report"));
            document.add(new Paragraph("ID: " + student.get("id").asText()));
            document.add(new Paragraph("Name: " + student.get("name").asText()));
            document.add(new Paragraph("Age: " + student.get("age").asText()));
            document.add(new Paragraph("Class: " + student.get("class_name").asText()));

            document.close();

            ByteArrayInputStream bis = new ByteArrayInputStream(baos.toByteArray());

            return ResponseEntity.ok()
                    .header("Content-Disposition", "attachment; filename=student_" + id + ".pdf")
                    .contentType(MediaType.APPLICATION_PDF)
                    .body(new InputStreamResource(bis));

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).build();
        }
    }
}