package com.example.demo.service;

import com.example.demo.dto.request.FiletoExelReq;

import java.io.OutputStream;
import java.util.List;

public interface FiletoExcelService {
    void exportClients(List<FiletoExelReq> clients, OutputStream outputStream);
}
