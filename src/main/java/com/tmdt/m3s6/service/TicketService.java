package com.tmdt.m3s6.service;

import com.tmdt.m3s6.repository.ParkingTicketRepository;
import com.tmdt.m3s6.response.TicketSummaryResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TicketService {
    private final ParkingTicketRepository parkingTicketRepository;

    public TicketService(ParkingTicketRepository parkingTicketRepository) {
        this.parkingTicketRepository = parkingTicketRepository;
    }
    public List<TicketSummaryResponse> getTodayTicketSummary() {
        return parkingTicketRepository.findTodayTicketSummaries();
    }
}
