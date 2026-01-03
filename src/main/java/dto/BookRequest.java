package dto;

import jakarta.validation.constraints.*;
import lombok.*;
import org.springframework.stereotype.Service;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class BookRequest {

    @NotBlank(message = "Title can not be null")
    @Size(max = 30, message = "title's length must be shorter than 30 symbols")
    private String title;

    @NotBlank(message = "Title can not be null")
    @Size(max = 30, message = "Author's full name length must be shorter than 30 symbols")
    private String author;

    @NotBlank(message = "ISBN can not be null")
    @Pattern(regexp = "^(\\d{10}|\\d{13})$", message = "ISBN should have 10 or 13 digits")
    private String isbn;

    @NotNull(message = "Publication year can not be null")
    @Max(value = 2026, message = "The year could not be more modern")
    private int publicationYear;

    @Min(value = 1, message = "minimal value of total copies must not be less than 1")
    @Max(value = 20, message = "maximum value of total copies must not be greater than 20")
    private int totalCopies;

    @Min(value = 0, message = "minimal value of available copies must not be less than 0")
    @Max(value = 20, message = "maximum value of available copies must not be greater than 20")
    private int availableCopies;
}
