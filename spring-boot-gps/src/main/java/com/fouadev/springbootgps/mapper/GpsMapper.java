package com.fouadev.springbootgps.mapper;

import com.fouadev.springbootgps.dto.GPSPointDTO;
import com.fouadev.springbootgps.entities.GPSPoint;
import org.springframework.stereotype.Component;



@Component
public class GpsMapper {

    public GPSPoint toEntity(GPSPointDTO gpsPointDTO) {
        return GPSPoint.builder()
                .speed(gpsPointDTO.getSpeed())
                .fuel(gpsPointDTO.getFuel())
                .temp(gpsPointDTO.getTemp())
                .x(gpsPointDTO.getX())
                .y(gpsPointDTO.getY())
                .z(gpsPointDTO.getZ())
                .ignition(gpsPointDTO.getIgnition())
                .rpm(gpsPointDTO.getRpm())
                .fuelRate(gpsPointDTO.getFuelRate())
                .tfu(gpsPointDTO.getTfu())
                .odo(gpsPointDTO.getOdo())
                .satInView(gpsPointDTO.getSatInView())
                .latitude(gpsPointDTO.getLatitude())
                .longitude(gpsPointDTO.getLongitude())
                .build();
    }

    public GPSPointDTO toDTO(GPSPoint gpsPoint) {
        return GPSPointDTO.builder()
                .date(gpsPoint.getId().getDate())
                .deviceId(gpsPoint.getId().getDeviceId())
                .speed(gpsPoint.getSpeed())
                .fuel(gpsPoint.getFuel())
                .temp(gpsPoint.getTemp())
                .x(gpsPoint.getX())
                .y(gpsPoint.getY())
                .z(gpsPoint.getZ())
                .odo(gpsPoint.getOdo())
                .ignition(gpsPoint.getIgnition())
                .latitude(gpsPoint.getLatitude())
                .longitude(gpsPoint.getLongitude())
                .heading(gpsPoint.getHeading())
                .build();
    }


}