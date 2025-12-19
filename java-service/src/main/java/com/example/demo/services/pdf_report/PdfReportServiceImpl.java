package com.example.demo.services.pdf_report;

import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.core.io.InputStreamResource;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

@Service
public class PdfReportServiceImpl implements PdfReportService {
    @Override
    public InputStreamResource generate(JsonNode student) {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();

        PdfWriter writer = new PdfWriter(baos);
        PdfDocument pdfDocument = new PdfDocument(writer);
        Document document = new Document(pdfDocument);

        document.add(new Paragraph("Student Report"));
        document.add(new Paragraph("------------------------"));

        document.add(new Paragraph("ID: " + student.path("id").asText("N/A")));
        document.add(new Paragraph("Name: " + student.path("name").asText("N/A")));
        document.add(new Paragraph("Class: " + student.path("class_name").asText("N/A")));
        document.add(new Paragraph("Section: " + student.path("section").asText("N/A")));
        document.add(new Paragraph("Age: " + student.path("age").asText("N/A")));

        document.close();

        return new InputStreamResource(new ByteArrayInputStream(baos.toByteArray()));
    }
}
