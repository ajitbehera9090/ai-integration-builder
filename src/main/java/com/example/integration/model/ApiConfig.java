
package com.example.integration.model;

import jakarta.persistence.*;

@Entity
public class ApiConfig {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String appName;
    private String baseUrl;
    private String endpoint;
    private String httpMethod;
    private String authToken;

    public String getAppName() { return appName; }
    public String getBaseUrl() { return baseUrl; }
    public String getEndpoint() { return endpoint; }
    public String getHttpMethod() { return httpMethod; }
    public String getAuthToken() { return authToken; }
}
