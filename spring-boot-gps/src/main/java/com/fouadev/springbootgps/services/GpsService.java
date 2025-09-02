package com.fouadev.springbootgps.services;

import com.fouadev.springbootgps.dto.GPSPointDTO;

import java.util.List;

public interface GpsService {
    List<GPSPointDTO> getPointsByDevice(Integer deviceId);
}
