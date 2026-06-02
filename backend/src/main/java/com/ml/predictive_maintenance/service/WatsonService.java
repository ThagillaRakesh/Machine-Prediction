package com.ml.predictive_maintenance.service;

import com.ml.predictive_maintenance.dto.PredictionRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
public class WatsonService {

    @Value("${ibm.api.key}")
    private String apiKey;

    @Value("${ibm.scoring.url}")
    private String scoringUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    public String getAccessToken() {

        String tokenUrl = "https://iam.cloud.ibm.com/identity/token";
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
        String body = "grant_type=urn:ibm:params:oauth:grant-type:apikey"
                        + "&apikey=" + apiKey;

        HttpEntity<String> request = new HttpEntity<>(body, headers);

        ResponseEntity<Map> response = restTemplate.postForEntity(
                        tokenUrl,
                        request,
                        Map.class
                );

        return response.getBody()
                .get("access_token")
                .toString();
    }

    public Map<String, Object> predict(PredictionRequest data) {

        String token = getAccessToken();

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);
        headers.setContentType(MediaType.APPLICATION_JSON);

        Map<String, Object> payload = new HashMap<>();
        Map<String, Object> inputData = new HashMap<>();

        inputData.put(
                "fields",
                Arrays.asList(
                        "Air temperature [K]",
                        "Process temperature [K]",
                        "Product ID",
                        "Rotational speed [rpm]",
                        "Target",
                        "Tool wear [min]",
                        "Torque [Nm]",
                        "Type",
                        "UDI"
                )
        );

        inputData.put(
                "values",
                Collections.singletonList(
                        Arrays.asList(
                                data.getAirTemperature(),
                                data.getProcessTemperature(),
                                data.getProductId(),
                                data.getRotationalSpeed(),
                                data.getTarget(),
                                data.getToolWear(),
                                data.getTorque(),
                                data.getType(),
                                data.getUdi()
                        )
                )
        );

        payload.put(
                "input_data",
                Collections.singletonList(inputData)
        );

        HttpEntity<Map<String, Object>> request =
                new HttpEntity<>(payload, headers);

        ResponseEntity<Map> response =
                restTemplate.exchange(
                        scoringUrl,
                        HttpMethod.POST,
                        request,
                        Map.class
                );

        Map body = response.getBody();

        List predictions =
                (List) body.get("predictions");

        Map predictionObj =
                (Map) predictions.get(0);

        List values =
                (List) predictionObj.get("values");

        List firstPrediction =
                (List) values.get(0);

        String prediction =
                (String) firstPrediction.get(0);

        List<Double> probabilities =
                (List<Double>) firstPrediction.get(1);

        double confidence =
                probabilities.stream()
                        .max(Double::compareTo)
                        .orElse(0.0) * 100;

        Map<String, Object> result =
                new HashMap<>();

        result.put("prediction", prediction);

        result.put(
                "confidence",
                Math.round(confidence * 100.0) / 100.0
        );

        return result;
    }
}