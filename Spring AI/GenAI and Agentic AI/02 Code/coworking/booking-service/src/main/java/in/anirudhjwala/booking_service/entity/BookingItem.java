package in.anirudhjwala.booking_service.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class BookingItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long deskId;

    private Integer hours;

    @ManyToOne
    @JoinColumn(name = "booking_id")
    private Booking booking;
}
