package in.anirudhjwala.booking_service.entity;

import in.anirudhjwala.booking_service.entity.types.BookingStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "bookings")
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String memberName;

    @Enumerated(EnumType.STRING)
    private BookingStatus bookingStatus;

    private Double totalPrice;

    @OneToMany(
            mappedBy = "booking",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<BookingItem> items;
}
