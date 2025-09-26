package com.example.demo.service.impl;
import com.example.demo.dto.request.FiletoExelReq;
import com.example.demo.service.FiletoExcelService;
import com.example.demo.utils.ExcelUtils2;
import org.springframework.stereotype.Service;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Service
public class FiletoExcelServiceImpl implements FiletoExcelService {

    @Override
    public void exportClients(List<FiletoExelReq> clients, OutputStream outputStream) {
        Map<String, Object> model = new HashMap<>();
        model.put("clients", clients);
        long totalAmount = clients.stream()
                .mapToLong(FiletoExelReq::getAmount)
                .sum();
        model.put("totalAmount", totalAmount);
        try (InputStream inputStream = this.getClass().getResourceAsStream("/templates/template.xlsx")) {
            if (inputStream == null) {
                throw new RuntimeException("Template not found in resources/template_exports");
            }
            ExcelUtils2.exportWithTemplate(inputStream, outputStream, model);
        } catch (NullPointerException e) {
            throw new RuntimeException("Template not found in resources/template_exports");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
