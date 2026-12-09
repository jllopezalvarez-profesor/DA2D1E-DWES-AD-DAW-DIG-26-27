package es.dwes.jllopezalvarez.school.common.repositories;

import es.dwes.jllopezalvarez.school.common.entities.Teacher;
import org.springframework.stereotype.Repository;

@Repository
public class TeacherRepositoryImpl extends RepositoryImpl<String, Teacher> implements TeacherRepository {
}
