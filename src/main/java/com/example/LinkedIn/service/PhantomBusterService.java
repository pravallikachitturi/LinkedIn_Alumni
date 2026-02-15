package com.example.LinkedIn.service;

import com.example.LinkedIn.dto.SearchRequestDTO;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class PhantomBusterService {

    private final RestTemplate restTemplate;

    @Value("${phantombuster.api.key}")
    private String apiKey;

    @Value("${phantombuster.agent.id}")
    private String agentId;

    private final String launchUrl = "https://api.phantombuster.com/api/v2/agents/launch";
    private final String fetchUrl = "https://api.phantombuster.com/api/v2/containers/fetch-output?id=";

    public String triggerAndFetch(SearchRequestDTO requestDTO) {

        try {

            HttpHeaders headers = new HttpHeaders();
            headers.set("X-Phantombuster-Key-1", apiKey);
            headers.setContentType(MediaType.APPLICATION_JSON);

            // -------- Launch Phantom --------
            String body = "{"
                    + "\"id\":\"" + agentId + "\","
                    + "\"argument\":{"
                    + "\"university\":\"" + requestDTO.getUniversity() + "\","
                    + "\"designation\":\"" + requestDTO.getDesignation() + "\","
                    + "\"passoutYear\":\"" + requestDTO.getPassoutYear() + "\""
                    + "}"
                    + "}";

            HttpEntity<String> entity = new HttpEntity<>(body, headers);

            ResponseEntity<String> launchResponse =
                    restTemplate.postForEntity(launchUrl, entity, String.class);

            ObjectMapper mapper = new ObjectMapper();
            JsonNode launchNode = mapper.readTree(launchResponse.getBody());

            String containerId = launchNode.path("containerId").asText();

            System.out.println("Launched containerId: " + containerId);

            // -------- Wait for execution --------
            Thread.sleep(15000);

            // -------- Fetch result --------
            HttpEntity<String> fetchEntity = new HttpEntity<>(headers);

            ResponseEntity<String> fetchResponse =
                    restTemplate.exchange(
                            fetchUrl + containerId,
                            HttpMethod.GET,
                            fetchEntity,
                            String.class
                    );

            System.out.println("Fetched result: " + fetchResponse.getBody());

            return fetchResponse.getBody();

        } catch (Exception e) {
            throw new RuntimeException("Phantom execution failed: " + e.getMessage());
        }
    }
}
