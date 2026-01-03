package dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
public class BookLoanRequest {
    private long bookId;
    private long readerId;

    // Эту аннотацию закомментировал, чтобы можно было провести тесты на просроченные книги
    //@Future(message = "A due date must be in the future")
    @Pattern(regexp = "^\\d{4}-\\d{2}-\\d{2}$", message = "Дата должна быть в формате yyyy-MM-dd")
    private String dueDate;
}
