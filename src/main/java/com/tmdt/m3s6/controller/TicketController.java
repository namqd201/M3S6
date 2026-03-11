package com.tmdt.m3s6.controller;

import com.tmdt.m3s6.response.ApiResponse;
import com.tmdt.m3s6.response.TicketSummaryResponse;
import com.tmdt.m3s6.service.TicketService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tickets")
public class TicketController {
    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @GetMapping("/summary")
    public ApiResponse<List<TicketSummaryResponse>> getTodaySummary() {

        List<TicketSummaryResponse> tickets =
                ticketService.getTodayTicketSummary();

        return new ApiResponse<>(
                true,
                "Get ticket summary success",
                tickets
        );
    }
}
