package in.anirudhjwala.booking_service.dto;

import lombok.Data;

import java.util.List;

@Data
public class BookingRequestDto {
    private Long id;
    private String memberName;
    private List<BookingRequestItemDto> items;
    private Double totalPrice;
}
