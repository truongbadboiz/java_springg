package com.example.demo.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class FiletoExelReq {
    private String firstname;
    private String lastname;
    private String documentType;
    private String documentNumber;
    private Long amount;

}
