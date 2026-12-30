package in.anirudhjwala.booking_service.client;

import in.anirudhjwala.booking_service.dto.BookingRequestDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(
        name = "space-service",
        path = "/spaces"
)
public interface SpaceFeignClient {

    @PutMapping("/desks/reserve-solts")
    Double reserveSlots(@RequestBody BookingRequestDto booking);

}
