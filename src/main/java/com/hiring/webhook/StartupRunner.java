package com.hiring.webhook;

import com.hiring.webhook.dto.SolutionRequest;
import com.hiring.webhook.dto.WebhookRequest;
import com.hiring.webhook.dto.WebhookResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class StartupRunner implements CommandLineRunner {

    private final RestTemplate restTemplate;

    @Value("${app.user.name}")
    private String userName;

    @Value("${app.user.regNo}")
    private String regNo;

    @Value("${app.user.email}")
    private String email;

    @Value("${app.api.base-url}")
    private String baseUrl;

    public StartupRunner(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("========================================");
        System.out.println("Starting Webhook Challenge Application");
        System.out.println("========================================");

        WebhookResponse webhookResponse = generateWebhook();
        
        if (webhookResponse != null && webhookResponse.getWebhook() != null) {
            System.out.println("Webhook generated successfully!");
            System.out.println("Webhook URL: " + webhookResponse.getWebhook());
            
            String sqlSolution = getSqlSolution();
            System.out.println("\nSQL Solution prepared:");
            System.out.println(sqlSolution);
            
            submitSolution(webhookResponse.getWebhook(), webhookResponse.getAccessToken(), sqlSolution);
        } else {
            System.err.println("Failed to generate webhook. Cannot proceed.");
        }

        System.out.println("\n========================================");
        System.out.println("Workflow completed!");
        System.out.println("========================================");
    }

    private WebhookResponse generateWebhook() {
        try {
            String generateWebhookUrl = baseUrl + "/generateWebhook/JAVA";
            
            WebhookRequest request = new WebhookRequest(userName, regNo, email);
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            
            HttpEntity<WebhookRequest> entity = new HttpEntity<>(request, headers);
            
            System.out.println("\nStep 1: Generating webhook...");
            System.out.println("POST " + generateWebhookUrl);
            System.out.println("Request: " + request);
            
            ResponseEntity<WebhookResponse> response = restTemplate.postForEntity(
                generateWebhookUrl,
                entity,
                WebhookResponse.class
            );
            
            System.out.println("Response Status: " + response.getStatusCode());
            return response.getBody();
            
        } catch (Exception e) {
            System.err.println("Error generating webhook: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    private String getSqlSolution() {
        System.out.println("\nStep 2: Preparing SQL solution...");
        System.out.println("Registration Number: " + regNo);
        
        String sqlQuery = 
            "SELECT " +
            "e1.EMP_ID, " +
            "e1.FIRST_NAME, " +
            "e1.LAST_NAME, " +
            "d.DEPARTMENT_NAME, " +
            "COUNT(e2.EMP_ID) AS YOUNGER_EMPLOYEES_COUNT " +
            "FROM EMPLOYEE e1 " +
            "JOIN DEPARTMENT d ON e1.DEPARTMENT = d.DEPARTMENT_ID " +
            "LEFT JOIN EMPLOYEE e2 ON e1.DEPARTMENT = e2.DEPARTMENT AND e2.DOB > e1.DOB " +
            "GROUP BY e1.EMP_ID, e1.FIRST_NAME, e1.LAST_NAME, d.DEPARTMENT_NAME " +
            "ORDER BY e1.EMP_ID DESC";
        
        return sqlQuery;
    }

    private void submitSolution(String webhookUrl, String accessToken, String sqlQuery) {
        try {
            SolutionRequest solutionRequest = new SolutionRequest(sqlQuery);
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set("Authorization", accessToken);
            
            HttpEntity<SolutionRequest> entity = new HttpEntity<>(solutionRequest, headers);
            
            System.out.println("\nStep 3: Submitting solution...");
            System.out.println("POST " + webhookUrl);
            System.out.println("Authorization: [TOKEN HIDDEN]");
            
            ResponseEntity<String> response = restTemplate.postForEntity(
                webhookUrl,
                entity,
                String.class
            );
            
            System.out.println("Response Status: " + response.getStatusCode());
            System.out.println("Response Body: " + response.getBody());
            
        } catch (Exception e) {
            System.err.println("Error submitting solution: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
