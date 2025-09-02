package com.fouadev.springbootgps.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;


@Embeddable
@Setter
@Getter
public class GpsPointId implements Serializable {

    @Column(name = "date", nullable = false)
    private LocalDateTime date;

    @Column(name = "id_device", nullable = false)
    private Integer deviceId;

    public GpsPointId() {}

    public GpsPointId(LocalDateTime date, Integer deviceId) {
        this.date = date;
        this.deviceId = deviceId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof GpsPointId)) return false;
        GpsPointId that = (GpsPointId) o;
        return Objects.equals(date, that.date) &&
                Objects.equals(deviceId, that.deviceId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(date, deviceId);
    }
}