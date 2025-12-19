package com.example.demo.services.pdf_report;

import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.core.io.InputStreamResource;

public interface PdfReportService {
    InputStreamResource generate(JsonNode student);
}
