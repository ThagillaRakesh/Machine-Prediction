package com.ml.predictive_maintenance.dto;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@Setter
@Getter
@NoArgsConstructor
public class PredictionRequest {
    private double airTemperature;
    private double processTemperature;
    private String productId;
    private int rotationalSpeed;
    private int target;
    private int toolWear;
    private double torque;
    private String type;
    private int udi;
}