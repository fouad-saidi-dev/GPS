package com.fouadev.springbootgps.dto;

import lombok.*;

import java.time.LocalDateTime;


@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class GPSPointDTO {
    private LocalDateTime date;
    private Integer deviceId;
    private Integer speed;
    private Integer fuel;
    private String temp;
    private Integer x;
    private Integer y;
    private Integer z;
    private Boolean ignition;
    private Integer rpm;
    private Double fuelRate;
    private Double tfu;
    private Double odo;
    private Integer satInView;
    private Integer satInUse;
    private Double latitude;
    private Double longitude;
    private Integer heading;
}