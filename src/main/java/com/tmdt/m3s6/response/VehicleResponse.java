package com.tmdt.m3s6.response;

import com.tmdt.m3s6.model.enums.VehicleType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VehicleResponse {

    private Long id;
    private String licensePlate;
    private String color;
    private VehicleType vehicleType;

    public VehicleResponse(Long id, String licensePlate, String color, VehicleType vehicleType) {
        this.id = id;
        this.licensePlate = licensePlate;
        this.color = color;
        this.vehicleType = vehicleType;
    }
}