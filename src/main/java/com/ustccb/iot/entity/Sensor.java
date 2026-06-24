package com.ustccb.iot.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Sensor {
    private Long id;
    private String nodeId;
    private String gasType;
    private Double value;
    private String status;
    private LocalDateTime createdAt;
}
