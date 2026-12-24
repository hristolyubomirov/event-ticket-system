package com.example.event_ticket_system.Booking;

import com.example.event_ticket_system.Events.Events;
import com.example.event_ticket_system.Users.Users;
import jakarta.persistence.*;

import lombok.Getter;
import lombok.Setter;


@Entity
@Table(name="booking_table" , schema = "booking_schema")
@Getter
@Setter
public class BookingTicket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bookingId;
    @ManyToOne
    @JoinColumn(name = "user_id")
    private Users user;
    @ManyToOne
    @JoinColumn(name = "event_id")
    private Events event;
    private Long seatNumber;
    @Enumerated(EnumType.STRING)
    private TicketsType ticketsType;

}



