package in.anirudhjwala.space_service.entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.stereotype.Service;

@Entity
@Table(name = "desks")
@Getter
@Setter
@Service
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Desk {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String label;

    private String zone;

    private Double hourlyRate;

    private Integer availableSlots;

}
