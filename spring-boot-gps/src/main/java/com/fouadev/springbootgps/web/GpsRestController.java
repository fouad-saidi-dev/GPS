package com.fouadev.springbootgps.web;

import com.fouadev.springbootgps.dto.GPSPointDTO;
import com.fouadev.springbootgps.services.GpsService;
import lombok.Getter;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/gps")
@CrossOrigin("*")
public class GpsRestController {

    private GpsService gpsService;

    public GpsRestController(GpsService gpsService) {
        this.gpsService = gpsService;
    }
    @GetMapping("/{deviceId}")
    public List<GPSPointDTO> geGpsPointDto(@PathVariable Integer deviceId) {
        return gpsService.getPointsByDevice(deviceId);
    }
}