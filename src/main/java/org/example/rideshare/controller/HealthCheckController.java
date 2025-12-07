package org.example.rideshare.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * Health Check Controller - Verifies MongoDB Connection
 * This endpoint helps us ensure MongoDB Atlas is properly connected
 */
@RestController
@RequestMapping("/api/health")
public class HealthCheckController {

    @Autowired
    private MongoTemplate mongoTemplate;

    /**
     * GET /api/health
     * Simple ping endpoint to verify server is running
     */
    @GetMapping
    public ResponseEntity<Map<String, Object>> ping() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "UP");
        response.put("message", "🚀 RideShare Backend is running!");
        response.put("timestamp", java.time.LocalDateTime.now());
        response.put("port", 8081);
        return ResponseEntity.ok(response);
    }

    /**
     * GET /api/health/check
     * Returns the status of MongoDB connection
     *
     * @return HTTP 200 if connected, HTTP 500 if failed
     */
    @GetMapping("/check")
    public ResponseEntity<Map<String, Object>> checkDatabaseConnection() {
        Map<String, Object> response = new HashMap<>();

        try {

            mongoTemplate.getDb().runCommand(new org.bson.Document("ping", 1));

            response.put("status", "SUCCESS");
            response.put("message", "✅ MongoDB Atlas Connection Successful!");
            response.put("database", mongoTemplate.getDb().getName());
            response.put("timestamp", java.time.LocalDateTime.now());

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            response.put("status", "FAILED");
            response.put("message", "❌ MongoDB Connection Failed!");
            response.put("error", e.getMessage());
            response.put("timestamp", java.time.LocalDateTime.now());

            return ResponseEntity.status(500).body(response);
        }
    }

    /**
     * GET /api/health/status
     * Simple server status check
     */
    @GetMapping("/status")
    public ResponseEntity<Map<String, String>> getStatus() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "Server is running ✅");
        response.put("port", "8081");
        response.put("application", "RideShare Backend");
        return ResponseEntity.ok(response);
    }
}

