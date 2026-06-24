package com.ustccb.iot.controller;

import com.ustccb.iot.entity.Sensor;
import com.ustccb.iot.service.SensorService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/sensors")
@RequiredArgsConstructor
public class SensorController {
    private final SensorService sensorService;

    @PostMapping
    public Sensor record(@RequestBody Sensor sensor) {
        return sensorService.record(sensor);
    }

    @GetMapping
    public List<Sensor> list() { return sensorService.list(); }

    @GetMapping("/node/{nodeId}")
    public List<Sensor> listByNode(@PathVariable String nodeId) {
        return sensorService.listByNode(nodeId);
    }

    @GetMapping("/stats")
    public Map<String, Object> stats() {
        return Map.of("warningCount", sensorService.warningCount(),
                      "totalNodes", 2);
    }
}
