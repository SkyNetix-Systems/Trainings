package in.anirudhjwala.booking_service.controller;

import in.anirudhjwala.booking_service.dto.BookingRequestDto;
import in.anirudhjwala.booking_service.service.BookingService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/core")
public class BookingController {
    private final BookingService bookingService;

    @GetMapping("/helloBookings")
    public String helloBookings() {
        return "Hello from Booking service";
    }

    @GetMapping
    public ResponseEntity<List<BookingRequestDto>> getAllBookings() {
        log.info("Fetching all bookings via controller");
        List<BookingRequestDto> bookings = bookingService.getAllBookings();
        return ResponseEntity.ok(bookings);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookingRequestDto> getBookingById(@PathVariable Long id) {
        log.info("Fetching booking via ID: {} via controller", id);
        BookingRequestDto booking = bookingService.getBookingById(id);
        return ResponseEntity.ok(booking);
    }

    @PostMapping("/create-booking")
    public ResponseEntity<BookingRequestDto> createBooking(@RequestBody BookingRequestDto booking) {
        log.info("Creating booking via controller: {}", booking);

        BookingRequestDto savedBooking = bookingService.createBooking(booking);
        return ResponseEntity.ok(savedBooking);
    }
}
