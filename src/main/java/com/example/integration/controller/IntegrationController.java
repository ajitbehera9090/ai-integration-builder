
package com.example.integration.controller;

import com.example.integration.model.TempUser;
import com.example.integration.service.IntegrationService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/integrations")
public class IntegrationController {

    private final IntegrationService integrationService;

    public IntegrationController(IntegrationService integrationService) {
        this.integrationService = integrationService;
    }

    @GetMapping("/calendly/users")
    public Iterable<TempUser> getUsers() throws Exception {
        return integrationService.fetchCalendlyUsers();
    }
}
