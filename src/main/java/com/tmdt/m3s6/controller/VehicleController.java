package com.tmdt.m3s6.controller;

import com.tmdt.m3s6.response.ApiResponse;
import com.tmdt.m3s6.response.PageResponse;
import com.tmdt.m3s6.response.VehicleResponse;
import com.tmdt.m3s6.service.VehicleService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/vehicles")
public class VehicleController {
    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @GetMapping
    public ApiResponse<PageResponse<VehicleResponse>> getVehicles(

            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,

            @RequestParam(required = false) String sortBy,
            @RequestParam(required = false) String direction,
            @RequestParam(required = false) String keyword
    ) {

        PageResponse<VehicleResponse> data =
                vehicleService.getPagedVehicles(page, size, sortBy, direction, keyword);

        return new ApiResponse<>(
                true,
                "Get vehicles success",
                data
        );
    }
}
