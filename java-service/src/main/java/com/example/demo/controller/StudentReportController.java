package com.example.demo.controller;

import com.example.demo.services.pdf_report.PdfReportService;
import com.example.demo.services.student.StudentService;
import com.fasterxml.jackson.databind.JsonNode;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/students")
@RequiredArgsConstructor
public class StudentReportController {
    private final PdfReportService pdfReportService;
    private final StudentService studentService;


    @GetMapping("/{id}/report")
    public ResponseEntity<InputStreamResource> generateReport(@PathVariable String id) {
        JsonNode studentJson = studentService.fetchStudent(id);
        InputStreamResource pdf = pdfReportService.generate(studentJson);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=student_" + id + ".pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }
}