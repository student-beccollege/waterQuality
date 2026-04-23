package com.project.watermonitor.controller;

import com.project.watermonitor.model.WaterData;
import com.project.watermonitor.service.SensorSimulator;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/simulator")
@CrossOrigin   // important for Angular
public class SimulatorController {

    private final SensorSimulator simulator;

    public SimulatorController(SensorSimulator simulator) {
        this.simulator = simulator;
    }

    @PostMapping("/start")
    public Map<String,String> start() {
        simulator.start();
        return Map.of("Message","Started");
    }

    @PostMapping("/stop")
    public Map<String,String>stop() {
        simulator.stop();
        return Map.of("message","Stopped");
    }

    @GetMapping("/data")
    public WaterData getData() {
        return simulator.generateData();
    }


}