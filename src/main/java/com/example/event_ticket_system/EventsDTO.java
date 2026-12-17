package com.example.event_ticket_system;

import com.jayway.jsonpath.internal.function.numeric.Min;
import lombok.Data;
import jakarta.validation.constraints.NotBlank;

import java.math.BigDecimal;
import java.time.LocalDateTime;


@Data
public class EventsDTO {
    @NotBlank
    private String eventName;
    private String category;
    private String location;
    private LocalDateTime eventDate;
    public BigDecimal price;
    public Long ticketsCount;
}
