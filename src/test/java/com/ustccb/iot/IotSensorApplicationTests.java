package com.ustccb.iot;

import com.ustccb.iot.entity.Sensor;
import com.ustccb.iot.service.SensorService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class IotSensorApplicationTests {
    @Autowired
    private SensorService sensorService;

    @Test
    void recordAndList() {
        Sensor s = new Sensor();
        s.setNodeId("TEST");
        s.setGasType("CO");
        s.setValue(10.0);
        s.setStatus("NORMAL");
        sensorService.record(s);
        assertNotNull(s.getId());
        assertTrue(sensorService.list().size() >= 1);
    }
}
