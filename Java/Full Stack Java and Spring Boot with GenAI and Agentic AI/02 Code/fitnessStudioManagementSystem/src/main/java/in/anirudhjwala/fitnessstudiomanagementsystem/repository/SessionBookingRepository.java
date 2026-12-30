package in.anirudhjwala.fitnessstudiomanagementsystem.repository;

import in.anirudhjwala.fitnessstudiomanagementsystem.entity.SessionBooking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SessionBookingRepository extends JpaRepository<SessionBooking, Long> {
}
