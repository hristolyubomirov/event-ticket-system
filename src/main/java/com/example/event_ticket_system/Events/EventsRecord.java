package com.example.event_ticket_system.Events;

import java.math.BigDecimal;

public record EventsRecord(String eventCategory, String eventName, Long eventId, BigDecimal price, String location) {

}
