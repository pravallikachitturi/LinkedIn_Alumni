package com.example.LinkedIn.dto;

import lombok.Builder;
import lombok.Data;
import java.util.List;

@Data
@Builder
public class ApiResponseDTO<T> {
    private String status;
    private T data;
}