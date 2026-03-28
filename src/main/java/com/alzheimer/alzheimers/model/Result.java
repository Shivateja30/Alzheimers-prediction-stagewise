package com.alzheimer.alzheimers.model;

import java.util.List;

public class Result {

    private String stage;
    private double probability;
    private List<String> reasons;

    // Constructor
    public Result(String stage, double probability, List<String> reasons) {
        this.stage = stage;
        this.probability = probability;
        this.reasons = reasons;
    }

    // Getter for stage
    public String getStage() {
        return stage;
    }

    // Getter for probability
    public double getProbability() {
        return probability;
    }

    // Getter for reasons
    public List<String> getReasons() {
        return reasons;
    }
}