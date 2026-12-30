package in.anirudhjwala.space_service.dto;

import lombok.Data;

import java.util.List;

@Data
public class BookingRequestDto {
    private String memberName;
    private List<BookingRequestItemDto> items;
}
