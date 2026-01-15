package info.camelismylove.libraryProject.requests;

import info.camelismylove.libraryProject.enums.Genre;
import info.camelismylove.libraryProject.models.Author;
import info.camelismylove.libraryProject.models.Book;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class BookCreateRequest {

    @NotBlank
    private String name;

    @Positive
    private int cost;

    @NotNull
    private Genre genre;

    @NotNull
    private Author author;

    public Book toBook(){
        return Book.builder().name(name)
                .cost(cost)
                .genre(genre)
                .author(author)
                .build();
    }
}
