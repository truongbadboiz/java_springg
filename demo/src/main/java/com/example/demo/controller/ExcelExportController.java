package com.example.demo.controller;



import com.example.demo.dto.request.FiletoExelReq;
import com.example.demo.service.FiletoExcelService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/v1/excel")
@RequiredArgsConstructor
public class ExcelExportController  {

    private final FiletoExcelService filetoExcelService;

    @PostMapping("/export")
    public void exportDataToExcelTemplateFile(  @RequestBody List<FiletoExelReq> request,HttpServletResponse response) {
        try {
            response.setContentType("application/octet-stream");
            response.setHeader("Content-Disposition", "attachment; filename=exportDataToExcelTemplate.xlsx");
            this.filetoExcelService.exportClients(request,response.getOutputStream());
            response.flushBuffer();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
