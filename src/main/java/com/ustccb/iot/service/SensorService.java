package com.ustccb.iot.service;

import com.ustccb.iot.entity.Sensor;
import com.ustccb.iot.mapper.SensorMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import java.time.Duration;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class SensorService {
    private final SensorMapper sensorMapper;
    private final StringRedisTemplate redis;

    public Sensor record(Sensor s) {
        sensorMapper.insert(s);
        // 缓存最新值 60s
        redis.opsForValue().set("sensor:latest:" + s.getNodeId() + ":" + s.getGasType(),
            String.valueOf(s.getValue()), Duration.ofSeconds(60));
        log.debug("record sensor: nodeId={}, type={}, value={}", s.getNodeId(), s.getGasType(), s.getValue());
        return s;
    }

    public List<Sensor> list() { return sensorMapper.findAll(); }

    public List<Sensor> listByNode(String nodeId) { return sensorMapper.findByNode(nodeId); }

    public int warningCount() { return sensorMapper.countByStatus("WARNING"); }
}
