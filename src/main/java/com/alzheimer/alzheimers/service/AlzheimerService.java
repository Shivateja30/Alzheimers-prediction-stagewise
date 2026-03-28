package com.alzheimer.alzheimers.service;

import com.alzheimer.alzheimers.model.*;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class AlzheimerService {

    public Result analyze(Patient p){

        int score = 0;
        List<String> reasons = new ArrayList<>();

        if(p.getMmse() < 24){
            score += 3;
            reasons.add("Low MMSE (cognitive decline)");
        }

        if(p.getMta() >= 2){
            score += 3;
            reasons.add("Brain atrophy in MRI");
        }

        if(p.getPtau().equalsIgnoreCase("High")){
            score += 2;
            reasons.add("High tau protein");
        }

        if(p.getLsmt() < 8){
            score += 2;
            reasons.add("Low memory score");
        }

        if(p.getGenetics().equalsIgnoreCase("Yes")){
            score += 1;
            reasons.add("Genetic risk present");
        }
        if(p.getSleepHours() < 6){
            score += 1;
            reasons.add("Low sleep duration affects brain function");
        }
        if(p.getHeartRate() > 100 || p.getHeartRate() < 60){
            score += 1;
            reasons.add("Abnormal heart rate may affect brain health");
        }
        String stage;

        if(score <= 2) stage = "Normal";
        else if(score <= 5) stage = "Mild Cognitive Impairment";
        else if(score <= 8) stage = "Moderate Alzheimer’s";
        else stage = "Severe Alzheimer’s";

        double probability = score / 13.0;

        return new Result(stage, probability, reasons);
    }
}