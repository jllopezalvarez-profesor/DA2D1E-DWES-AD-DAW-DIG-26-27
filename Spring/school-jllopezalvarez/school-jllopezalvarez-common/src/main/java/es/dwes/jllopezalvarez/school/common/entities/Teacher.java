package es.dwes.jllopezalvarez.school.common.entities;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class Teacher {
    private String teacherId;
    private String firstName;
    private String lastName;
}
