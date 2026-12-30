package in.anirudhjwala.booking_service.service;

import in.anirudhjwala.booking_service.client.SpaceFeignClient;
import in.anirudhjwala.booking_service.dto.BookingRequestDto;
import in.anirudhjwala.booking_service.entity.Booking;
import in.anirudhjwala.booking_service.entity.BookingItem;
import in.anirudhjwala.booking_service.entity.types.BookingStatus;
import in.anirudhjwala.booking_service.repository.BookingRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class BookingService {
    private final BookingRepository bookingRepository;
    private final ModelMapper modelMapper;
    private final SpaceFeignClient spaceFeignClient;

    public List<BookingRequestDto> getAllBookings() {
        log.info("Fetching all bookings");
        List<Booking> bookings = bookingRepository.findAll();
        return bookings.stream().map(booking -> modelMapper.map(booking, BookingRequestDto.class)).toList();
    }

    public BookingRequestDto getBookingById(Long bookingId) {
        log.info("Fetching booking with ID: {}", bookingId);
        Booking booking = bookingRepository.findById(bookingId).orElseThrow(() -> new RuntimeException("Booking not found"));
        return modelMapper.map(booking, BookingRequestDto.class);
    }

    // @Retry(name = "createBookingRetry", fallbackMethod = "createBookingFallback")
    // @RateLimiter(name = "createBookingRateLimiter", fallbackMethod = "createBookingFallback")
    @CircuitBreaker(name = "createBookingCircuitBreaker", fallbackMethod = "createBookingFallback")
    public BookingRequestDto createBooking(BookingRequestDto booking) {
        log.info("========================================");
        log.info("🟢 CREATE BOOKING REQUEST RECEIVED");
        log.info("🛡️ CircuitBreaker: createBookingCircuitBreaker");
        log.info("📞 Calling Space Service...");
        log.info("========================================");

        Double totalPrice;

        try {
            totalPrice = spaceFeignClient.reserveSlots(booking);

            log.info("✅ Space Service call SUCCESS");
            log.info("💰 Total price returned: {}", totalPrice);
        } catch (Exception e) {
            log.error("❌ Space Service call FAILED");
            log.error("❌ Reason: {}", e.getMessage());

            throw e;
        }

        Booking incomingBooking = modelMapper.map(booking, Booking.class);
        for (BookingItem item : incomingBooking.getItems()) {
            item.setBooking(incomingBooking);
        }
        incomingBooking.setTotalPrice(totalPrice);
        incomingBooking.setBookingStatus(BookingStatus.CONFIRMED);

        Booking savedBooking = bookingRepository.save(incomingBooking);

        log.info("✅ Booking saved successfully");
        log.info("🟢 CREATE BOOKING COMPLETED");
        log.info("========================================");

        return modelMapper.map(savedBooking, BookingRequestDto.class);
    }

    public BookingRequestDto createBookingFallback(
            BookingRequestDto booking,
            Throwable throwable
    ) {
        log.error("========================================");
        log.error("🔴 CIRCUIT BREAKER FALLBACK TRIGGERED");
        log.error("🛡️ CircuitBreaker: createBookingCircuitBreaker");
        log.error("❌ Request could not be completed");
        log.error("❌ Reason: {}", throwable.getMessage());
        log.error("⚡ Space Service call was blocked/failed");
        log.error("========================================");

        return new BookingRequestDto();
    }

}
