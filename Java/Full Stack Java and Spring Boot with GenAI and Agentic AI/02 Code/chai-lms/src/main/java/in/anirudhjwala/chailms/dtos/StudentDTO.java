package in.anirudhjwala.chailms.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class StudentDTO {
    private Long id;

    @NotBlank(message = "Name field cannot be blank")
    @Size(min = 3, max = 36, message = "No of characters should be in range of: (3, 36)")
    private String name;

    @NotBlank(message = "Email field cannot be blank")
    @Email(message = "Email should be a valid input")
    private String email;

    @NotNull(message = "Age field cannot be blank")
    @Min(value = 3, message = "Age of student must be min of 3 years")
    @Max(value = 18, message = "Age of student cannot be greater than 18 years")
    private Integer age;

    @PastOrPresent(message = "Date of joining cannot be in future")
    private LocalDate dateOfJoining;

    @AssertTrue(message = "Student should be active")
    @JsonProperty("isActive")
    private Boolean isActive;
}
