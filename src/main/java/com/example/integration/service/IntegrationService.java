
package com.example.integration.service;

import com.example.integration.client.GenericApiClient;
import com.example.integration.model.ApiConfig;
import com.example.integration.model.TempUser;
import com.example.integration.repository.ApiConfigRepository;
import com.example.integration.repository.TempUserRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.util.Iterator;

@Service
public class IntegrationService {

    private final ApiConfigRepository apiConfigRepository;
    private final TempUserRepository tempUserRepository;
    private final GenericApiClient apiClient;
    private final ObjectMapper mapper = new ObjectMapper();

    public IntegrationService(ApiConfigRepository apiConfigRepository,
                              TempUserRepository tempUserRepository,
                              GenericApiClient apiClient) {
        this.apiConfigRepository = apiConfigRepository;
        this.tempUserRepository = tempUserRepository;
        this.apiClient = apiClient;
    }

    public Iterable<TempUser> fetchCalendlyUsers() throws Exception {
        ApiConfig config = apiConfigRepository.findByAppName("Calendly");
        String response = apiClient.call(config);

        JsonNode root = mapper.readTree(response);
        Iterator<JsonNode> users = root.get("collection").elements();

        while (users.hasNext()) {
            JsonNode user = users.next();
            TempUser temp = new TempUser();
            temp.setExternalId(user.get("uri").asText());
            temp.setName(user.get("name").asText());
            temp.setEmail(user.get("email").asText());
            temp.setSourceApp("Calendly");
            tempUserRepository.save(temp);
        }

        return tempUserRepository.findAll();
    }
}
