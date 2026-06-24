package com.ustccb.iot.scheduler;

import com.ustccb.iot.service.SensorService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class HeartbeatMonitor {
    private final SensorService sensorService;

    // 每 30s 心跳检测
    @Scheduled(fixedRate = 30000)
    public void heartbeat() {
        int warning = sensorService.warningCount();
        log.info("[heartbeat] warningCount={} ts={}", warning, System.currentTimeMillis());
    }
}
