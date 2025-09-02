package com.fouadev.springbootgps.services.impl;

import com.fouadev.springbootgps.dto.GPSPointDTO;
import com.fouadev.springbootgps.entities.GPSPoint;
import com.fouadev.springbootgps.mapper.GpsMapper;
import com.fouadev.springbootgps.repositories.GPSRepository;
import com.fouadev.springbootgps.services.GpsService;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class GpsServiceImpl implements GpsService {

    private GPSRepository gpsRepository;
    private GpsMapper gpsMapper;

    public GpsServiceImpl(GPSRepository gpsRepository, GpsMapper gpsMapper) {
        this.gpsRepository = gpsRepository;
        this.gpsMapper = gpsMapper;
    }


    public List<GPSPointDTO> getPointsByDevice(Integer deviceId) {
        return gpsRepository.findAll()
                .stream()
                .filter(p -> p.getId().getDeviceId().equals(deviceId))
                .map(gpsMapper::toDTO)
                .toList();
    }
}