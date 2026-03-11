package com.tmdt.m3s6.repository;

import com.tmdt.m3s6.model.entity.ParkingTicket;
import com.tmdt.m3s6.response.TicketSummaryResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ParkingTicketRepository extends JpaRepository<ParkingTicket, Long> {

    @Query("""
        SELECT new com.tmdt.m3s6.response.TicketSummaryResponse(
            t.id,
            v.licensePlate,
            z.name,
            t.checkInTime,
            t.checkOutTime
        )
        FROM ParkingTicket t
        JOIN t.vehicle v
        JOIN t.zone z
        WHERE DATE(t.checkInTime) = CURRENT_DATE
    """)
    List<TicketSummaryResponse> findTodayTicketSummaries();
}
