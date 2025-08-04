package com.tundo.app.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class QueryRequestDto {
    private String queryID;
    private String  message;
    private String  userId;
    private int age;
    private String goal;
    private double investmentAmount;
    private String freeTextQuery;

}

