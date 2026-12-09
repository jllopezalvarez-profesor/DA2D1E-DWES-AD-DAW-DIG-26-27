package es.dwes.jllopezalvarez.school.common.entities;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Builder
public class Student implements Entity<Long> {
    private Long studentId; /* Podría ser id */
    private String documentId;
    private String firstName;
    private String lastName;
    private LocalDate birthDate;
    private LocalDate createdAt;
    private String imageUrl;

    @Override
    public Long getId() {
        return this.studentId;
    }
}
