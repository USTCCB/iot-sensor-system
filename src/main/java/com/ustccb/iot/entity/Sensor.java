package com.ustccb.iot.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class Sensor {
    private Long id;
    private String nodeId;
    private String gasType;
    private BigDecimal value;
    private String status;
    private LocalDateTime createdAt;
}
