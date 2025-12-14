
package com.example.integration.repository;

import com.example.integration.model.ApiConfig;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApiConfigRepository extends JpaRepository<ApiConfig, Long> {
    ApiConfig findByAppName(String appName);
}
