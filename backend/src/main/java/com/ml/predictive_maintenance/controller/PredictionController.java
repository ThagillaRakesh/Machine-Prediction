package com.ml.predictive_maintenance.controller;

import com.ml.predictive_maintenance.dto.PredictionRequest;
import com.ml.predictive_maintenance.service.WatsonService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class PredictionController {
    private final WatsonService watsonService;

    public PredictionController(WatsonService watsonService) {
        this.watsonService = watsonService;
    }

    @PostMapping("/predict")
    public Object predict(@RequestBody PredictionRequest request) {
        return watsonService.predict(request);
    }
}