package dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class BookResponse {
    private long id;
    private String title;
    private String author;
    private String isbn;
    private int publicationYear;
    private int totalCopies;
    private int availableCopies;
}
