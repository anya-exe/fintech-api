package com.fintech.api.controller;

import com.fintech.api.dto.HealthCheckResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.actuate.health.HealthEndpoint;
import org.springframework.boot.actuate.health.Status;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

/**
 * Health Check Endpoint for monitoring
 */
@RestController
@RequestMapping("/api/v1")
public class HealthCheckController {

    @Autowired(required = false)
    private HealthEndpoint healthEndpoint;

    /**
     * Checks health of the application
     *
     * Returns:
     * - 200 OK if application is healthy
     * - 503 Service Unavailable if unhealthy (database down, etc.)
     *
     * @return Health status with timestamp
     */
    @GetMapping("/health")
    public ResponseEntity<HealthCheckResponse> healthCheck() {

        boolean isHealthy = true;
        Map<String, String> checks = new HashMap<>();

        if (healthEndpoint != null) {
            var healthComponent = healthEndpoint.health();
            Status status = healthComponent.getStatus();
            isHealthy = status.equals(Status.UP);

            checks.put("application", status.getCode());

            checks.put("database", isHealthy ? "UP" : "DOWN");
        } else {
            // Fallback if Actuator is not configured
            checks.put("application", "UP");
            checks.put("note", "Basic health check - Actuator not configured");
        }

        HealthCheckResponse response = HealthCheckResponse.builder()
                .status(isHealthy ? "UP" : "DOWN")
                .timestamp(Instant.now())
                .service("fintech-api")
                .version("1.0.0")
                .checks(checks)
                .build();

        // Return 503 if unhealthy (load balancers will stop routing traffic)
        if (!isHealthy) {
            return ResponseEntity.status(503).body(response);
        }

        return ResponseEntity.ok(response);
    }

    /**
     * Quick ping to check that the application is running
     *
     * @return ResponseEntity with pong and timestamp
     */
    @GetMapping("/ping")
    public ResponseEntity<Map<String, String>> ping() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "pong");
        response.put("timestamp", Instant.now().toString());
        return ResponseEntity.ok(response);
    }
}