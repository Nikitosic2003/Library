package dto;

import com.myapp.library.statuses.BookLoanStatus;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;

@Getter
@Setter
@ToString
@NoArgsConstructor
public class BookLoanResponse {
    private long id;
    private long bookId;
    private long readerId;
    private LocalDate loanDate;
    private LocalDate dueDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, columnDefinition = "VARCHAR(20) DEFAULT 'ISSUED'")
    private BookLoanStatus status;

    private LocalDate returnDate;
}
