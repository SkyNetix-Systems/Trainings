package in.anirudhjwala.booking_service.dto;

import lombok.Data;

@Data
public class BookingRequestItemDto {
    private Long id;
    private Long deskId;
    private Integer hours;
}
