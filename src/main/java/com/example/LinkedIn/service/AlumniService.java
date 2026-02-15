package com.example.LinkedIn.service;

import com.example.LinkedIn.Entity.Alumni;
import com.example.LinkedIn.dto.SearchRequestDTO;
import com.example.LinkedIn.repository.AlumniRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AlumniService {

    private final PhantomBusterService phantomBusterService;
    private final AlumniRepository alumniRepository;

    public List<Alumni> searchAlumni(SearchRequestDTO requestDTO) {

        try {

            String rawResponse =
                    phantomBusterService.triggerAndFetch(requestDTO);

            System.out.println("========= PHANTOM RAW RESPONSE =========");
            System.out.println(rawResponse);
            System.out.println("========================================");

            List<Alumni> alumniList = parseResponse(rawResponse);

            if (alumniList != null && !alumniList.isEmpty()) {
                alumniRepository.saveAll(alumniList);
                return alumniList;
            }

            System.out.println("Phantom returned empty data. Falling back to DB.");

        } catch (Exception e) {
            System.out.println("Phantom failed: " + e.getMessage());
            System.out.println("Falling back to DB.");
        }

        // Fallback
        return alumniRepository.findAll();
    }

    public List<Alumni> getAllAlumni() {
        return alumniRepository.findAll();
    }

    private List<Alumni> parseResponse(String json) {

        try {

            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(json);

            // Check exitCode
            if (root.has("exitCode") && root.path("exitCode").asInt() != 0) {
                throw new RuntimeException("Phantom execution failed with exitCode: "
                        + root.path("exitCode").asInt());
            }

            JsonNode resultNode = root.path("result");

            List<Alumni> alumniList = new ArrayList<>();

            if (resultNode.isArray()) {

                for (JsonNode node : resultNode) {

                    Alumni alumni = Alumni.builder()
                            .name(node.path("fullName").asText())
                            .currentRole(node.path("jobTitle").asText())
                            .university(node.path("schoolName").asText())
                            .location(node.path("location").asText())
                            .linkedinHeadline(node.path("headline").asText())
                            .passoutYear(null)
                            .build();

                    alumniList.add(alumni);
                }
            }

            return alumniList;

        } catch (Exception e) {
            throw new RuntimeException("Failed to parse Phantom response");
        }
    }
}
