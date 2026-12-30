package in.anirudhjwala.space_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(
        name = "booking-service",
        path = "/bookings"
)
public interface BookingsFeignClient {

    @GetMapping("/core/helloBookings")
    String helloBookings();

}
