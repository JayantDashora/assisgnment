package com.assignment.assisgnment;

import org.springframework.boot.CommandLineRunner;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Component
public class SolutionRunner implements CommandLineRunner {

    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public void run(String... args) throws Exception {
        // Step 1: Generate Webhook
        Map<String, String> requestBody = new HashMap<>();
        requestBody.put("name", "John Doe");
        requestBody.put("regNo", "REG12347"); // Replace with your actual registration number
        requestBody.put("email", "john@example.com"); // Replace with your actual email

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, String>> requestEntity = new HttpEntity<>(requestBody, headers);

        String generateWebhookUrl = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";

        try {
            Map<String, Object> response = restTemplate.postForObject(generateWebhookUrl, requestEntity, Map.class);
            String webhookUrl = (String) response.get("webhookUrl");
            String accessToken = (String) response.get("accessToken");

            // Step 2: Solve the SQL Problem
            // The problem specifies to solve Question 2 for even registration numbers.
            // The solution is a single SQL query.
            String finalQuery = "SELECT e.EMP_ID, e.FIRST_NAME, e.LAST_NAME, d.DEPARTMENT_NAME, COUNT(CASE WHEN e_younger.DOB > e.DOB THEN 1 ELSE NULL END) AS YOUNGER_EMPLOYEES_COUNT FROM EMPLOYEE e JOIN DEPARTMENT d ON e.DEPARTMENT = d.DEPARTMENT_ID LEFT JOIN EMPLOYEE e_younger ON e.DEPARTMENT = e_younger.DEPARTMENT GROUP BY e.EMP_ID, e.FIRST_NAME, e.LAST_NAME, d.DEPARTMENT_NAME ORDER BY e.EMP_ID DESC;";
            
            // Step 3: Submit the Solution
            Map<String, String> solutionBody = new HashMap<>();
            solutionBody.put("finalQuery", finalQuery);

            HttpHeaders solutionHeaders = new HttpHeaders();
            solutionHeaders.setBearerAuth(accessToken);
            solutionHeaders.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<Map<String, String>> solutionEntity = new HttpEntity<>(solutionBody, solutionHeaders);

            String testWebhookUrl = "https://bfhldevapigw.healthrx.co.in/hiring/testWebhook/JAVA";
            
            String solutionResponse = restTemplate.postForObject(testWebhookUrl, solutionEntity, String.class);

            System.out.println("Solution Submission Response: " + solutionResponse);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}