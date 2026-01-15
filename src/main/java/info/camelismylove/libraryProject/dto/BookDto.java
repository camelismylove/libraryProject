package info.camelismylove.libraryProject.dto;

import info.camelismylove.libraryProject.enums.Genre;
import info.camelismylove.libraryProject.models.Author;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class BookDto {

    private String name;
    private int cost;
    private Genre genre;
    private Author author;
}