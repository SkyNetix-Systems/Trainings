package in.anirudhjwala.fitnessstudiomanagementsystem;

import in.anirudhjwala.fitnessstudiomanagementsystem.entity.SessionBooking;
import in.anirudhjwala.fitnessstudiomanagementsystem.service.MemberService;
import in.anirudhjwala.fitnessstudiomanagementsystem.service.SessionBookingService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;

@SpringBootTest
public class SessionBookingTests {

    @Autowired
    private SessionBookingService sessionBookingService;

    @Autowired
    private MemberService memberService;

    @Test
    void testCreateSessionBooking() {
        SessionBooking sessionBooking = SessionBooking
                .builder()
                .sessionTime(LocalDateTime.of(2025, 11, 1, 14, 0, 0))
                .reason("Personal Training Session - Back")
                .build();

        SessionBooking updatedSessionBooking = sessionBookingService.createNewSessionBooking(
                sessionBooking,
                1L,
                2L
        );

        System.out.println(updatedSessionBooking);

        memberService.deleteMember(1L);
    }

}
