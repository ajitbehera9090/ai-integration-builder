
package com.example.integration.client;

import com.example.integration.model.ApiConfig;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class GenericApiClient {

    private final RestTemplate restTemplate = new RestTemplate();

    public String call(ApiConfig config) {
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(config.getAuthToken());

        HttpEntity<Void> entity = new HttpEntity<>(headers);

        String url = config.getBaseUrl() + config.getEndpoint();

        ResponseEntity<String> response = restTemplate.exchange(
                url,
                HttpMethod.valueOf(config.getHttpMethod()),
                entity,
                String.class
        );

        return response.getBody();
    }
}
