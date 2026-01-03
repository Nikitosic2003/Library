package com.myapp.library.entities;

import com.myapp.library.statuses.BookLoanStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.CreationTimestamp;
import org.springframework.boot.context.properties.bind.DefaultValue;

import java.time.LocalDate;

@Entity
@Getter
@Setter
public class BookLoan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne
    @NotNull(message = "Book can not be null")
    private Book book;

    @ManyToOne
    @NotNull(message = "Reader can not be null")
    private Reader reader;

    @CreationTimestamp
    private LocalDate loanDate;

    @NotNull(message = "Due date can not be null")
    private LocalDate dueDate;

    @Setter
    private LocalDate returnDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, columnDefinition = "VARCHAR(20) DEFAULT 'ISSUED'")
    private BookLoanStatus status;

    public BookLoan(Book book, Reader reader, LocalDate dueDate) {
        this.book = book;
        this.reader = reader;
        this.dueDate = dueDate;
    }

    public BookLoan() {

    }
}
