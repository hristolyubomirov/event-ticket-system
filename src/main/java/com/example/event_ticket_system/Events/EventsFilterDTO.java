package com.example.event_ticket_system.Events;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EventsFilterDTO {
    private String eventName;
    private String category;
    private String location;
    private LocalDate start;
    private LocalDate end;
    private BigDecimal priceFrom;
    private BigDecimal priceTo;



}

