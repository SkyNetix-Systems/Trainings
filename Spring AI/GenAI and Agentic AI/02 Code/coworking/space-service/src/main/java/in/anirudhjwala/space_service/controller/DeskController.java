package in.anirudhjwala.space_service.controller;

import in.anirudhjwala.space_service.client.BookingsFeignClient;
import in.anirudhjwala.space_service.dto.BookingRequestDto;
import in.anirudhjwala.space_service.dto.DeskDto;
import in.anirudhjwala.space_service.service.DeskService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/desks")
public class DeskController {
    private final DeskService deskService;

    private final RestClient restClient;
    private final BookingsFeignClient bookingsFeignClient;
    // private final DiscoveryClient discoveryClient;

    @GetMapping("/fetchBookings")
    public String fetchFromBookingsService(HttpServletRequest request) {
        log.info(request.getHeader("X-Custom-Header"));

        /* Location
        ServiceInstance serviceInstance = discoveryClient.getInstances("booking-service").getFirst();

        return restClient.get()
                .uri(serviceInstance.getUri() + "/bookings/core/helloBookings")
                .retrieve()
                .body(String.class);
         */
        return bookingsFeignClient.helloBookings();
    }

    @GetMapping
    public ResponseEntity<List<DeskDto>> getAllDesks() {
        List<DeskDto> desks = deskService.getAllDesks();
        return ResponseEntity.ok(desks);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DeskDto> getDeskById(@PathVariable Long id) {
        DeskDto desk = deskService.getDeskById(id);
        return ResponseEntity.ok(desk);
    }

    @PutMapping("/reserve-solts")
    public ResponseEntity<Double> reserveSlots(@RequestBody BookingRequestDto booking) {
        Double totalPrice = deskService.reserveSlots(booking);
        return ResponseEntity.ok(totalPrice);
    }
}
