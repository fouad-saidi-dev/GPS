package com.fouadev.springbootgps.repositories;

import com.fouadev.springbootgps.entities.GPSPoint;
import com.fouadev.springbootgps.entities.GpsPointId;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Created by : Fouad SAIDI on 28/08/2025
 *
 * @author : Fouad SAIDI
 * @date : 28/08/2025
 * @project : spring-boot-gps
 */

public interface GPSRepository extends JpaRepository<GPSPoint, GpsPointId> {

}