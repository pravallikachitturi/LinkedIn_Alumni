package com.example.LinkedIn.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import com.example.LinkedIn.Entity.Alumni;
import com.example.LinkedIn.dto.ApiResponseDTO;
import com.example.LinkedIn.dto.SearchRequestDTO;
import com.example.LinkedIn.service.AlumniService;

import java.util.List;

@RestController
@RequestMapping("/api/alumni")
@RequiredArgsConstructor
public class AlumniController {

    private final AlumniService alumniService;

    @PostMapping("/search")
    public ApiResponseDTO<List<Alumni>> searchAlumni(
            @RequestBody SearchRequestDTO requestDTO) {

        List<Alumni> result = alumniService.searchAlumni(requestDTO);

        return ApiResponseDTO.<List<Alumni>>builder()
                .status("success")
                .data(result)
                .build();
    }


    @GetMapping("/all")
    public ApiResponseDTO<List<Alumni>> getAll() {

        return ApiResponseDTO.<List<Alumni>>builder()
                .status("success")
                .data(alumniService.getAllAlumni())
                .build();
    }

}
