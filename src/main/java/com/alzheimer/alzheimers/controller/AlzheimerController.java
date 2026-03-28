package com.alzheimer.alzheimers.controller;

import com.alzheimer.alzheimers.model.Patient;
import com.alzheimer.alzheimers.model.Result;
import com.alzheimer.alzheimers.service.AlzheimerService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AlzheimerController {

    @Autowired
    private AlzheimerService service;

    @GetMapping("/")
    public String home(){
        return "index";
    }

    @PostMapping("/predict")
    public String predict(Patient p, Model model){

        Result result = service.analyze(p);

        model.addAttribute("stage", result.getStage());
        model.addAttribute("probability", result.getProbability());
        model.addAttribute("reasons", result.getReasons());

        return "result";
    }

    @GetMapping("/precautions")
    public String precautions(@RequestParam String stage, Model model){
        model.addAttribute("stage", stage);
        return "precautions";
    }
}