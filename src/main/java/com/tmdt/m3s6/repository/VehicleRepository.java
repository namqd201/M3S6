package com.tmdt.m3s6.repository;

import com.tmdt.m3s6.model.entity.Vehicle;
import com.tmdt.m3s6.response.VehicleResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    @Query("""
            SELECT new com.tmdt.m3s6.response.VehicleResponse(
                v.id,
                v.licensePlate,
                v.color,
                v.type
            )
            FROM Vehicle v
            WHERE (:keyword IS NULL
                   OR v.licensePlate LIKE %:keyword%)
           """)
    Page<VehicleResponse> findAllByKeyword(String keyword, Pageable pageable);
}
