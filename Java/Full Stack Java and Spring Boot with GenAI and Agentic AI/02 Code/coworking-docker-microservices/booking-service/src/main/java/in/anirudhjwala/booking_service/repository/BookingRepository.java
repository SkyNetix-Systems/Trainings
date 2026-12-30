package in.anirudhjwala.booking_service.repository;

import in.anirudhjwala.booking_service.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}
