
package com.example.integration.model;

import jakarta.persistence.*;

@Entity
public class TempUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String externalId;
    private String name;
    private String email;
    private String sourceApp;

    public void setExternalId(String externalId) { this.externalId = externalId; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setSourceApp(String sourceApp) { this.sourceApp = sourceApp; }
}
