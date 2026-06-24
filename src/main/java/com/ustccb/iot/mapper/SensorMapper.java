package com.ustccb.iot.mapper;

import com.ustccb.iot.entity.Sensor;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface SensorMapper {
    int insert(Sensor sensor);
    List<Sensor> findAll();
    List<Sensor> findByNode(@Param("nodeId") String nodeId);
    int countByStatus(@Param("status") String status);
}
