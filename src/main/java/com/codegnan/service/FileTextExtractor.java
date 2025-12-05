package com.codegnan.service;

import java.io.InputStream;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class FileTextExtractor {

    public String extractText(MultipartFile file) throws Exception {
        String name = file.getOriginalFilename().toLowerCase();

        if (name.endsWith(".pdf")) {
            return extractPdf(file.getInputStream());
        } else if (name.endsWith(".docx")) {
            return extractDocx(file.getInputStream());
        } else if (name.endsWith(".txt")) {
            return new String(file.getBytes());
        }

        throw new IllegalArgumentException("Unsupported file type: " + name);
    }

    private String extractPdf(InputStream input) throws Exception {
        PDDocument doc = PDDocument.load(input);
        PDFTextStripper stripper = new PDFTextStripper();
        String text = stripper.getText(doc);
        doc.close();
        return text;
    }

    private String extractDocx(InputStream input) throws Exception {
        XWPFDocument doc = new XWPFDocument(input);
        StringBuilder sb = new StringBuilder();

        doc.getParagraphs().forEach(p -> sb.append(p.getText()).append("\n"));
        doc.close();

        return sb.toString();
    }
}
