package in.anirudhjwala.space_service.service;

import in.anirudhjwala.space_service.dto.BookingRequestDto;
import in.anirudhjwala.space_service.dto.BookingRequestItemDto;
import in.anirudhjwala.space_service.dto.DeskDto;
import in.anirudhjwala.space_service.entity.Desk;
import in.anirudhjwala.space_service.repository.DeskRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class DeskService {
    private final DeskRepository deskRepository;
    private final ModelMapper modelMapper;

    public List<DeskDto> getAllDesks() {
        log.info("Fetching all desks");
        List<Desk> desks = deskRepository.findAll();

        return desks.stream()
                .map(desk -> modelMapper.map(desk, DeskDto.class))
                .toList();
    }

    public DeskDto getDeskById(Long id) {
        log.info("Fetching desk with ID: {}", id);
        Optional<Desk> desk = deskRepository.findById(id);

        return desk.map(item -> modelMapper.map(item, DeskDto.class))
                .orElseThrow(() -> new RuntimeException("Desk not found"));
    }

    @Transactional
    public Double reserveSlots(BookingRequestDto booking) {
        log.info("Making a reservation inside the space service");
        double totalPrice = 0.0;

        for (BookingRequestItemDto item : booking.getItems()) {
            Long deskId = item.getDeskId();
            Integer hours = item.getHours();

            Desk desk = deskRepository.findById(deskId).orElseThrow(() ->
                    new RuntimeException("Desk with id " + deskId + " is not available")
            );

            if (desk.getAvailableSlots() < hours) {
                throw new RuntimeException("Desk cannot be booking for the requested hours");
            }

            totalPrice += desk.getHourlyRate() * hours;
            desk.setAvailableSlots(desk.getAvailableSlots() - hours);

            deskRepository.save(desk);
        }

        return totalPrice;
    }
}
