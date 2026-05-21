package com.example.demotestss07.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ApiDataResponse<T> { // generic (kiểu chung có biến đị diện là T)
    private String status;
    private String message;
    private Boolean success;
    private T data;
    private T error;
}
