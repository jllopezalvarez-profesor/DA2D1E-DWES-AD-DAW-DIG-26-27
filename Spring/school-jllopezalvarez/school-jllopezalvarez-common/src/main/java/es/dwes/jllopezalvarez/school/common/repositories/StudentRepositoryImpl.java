package es.dwes.jllopezalvarez.school.common.repositories;

import es.dwes.jllopezalvarez.school.common.entities.Student;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class StudentRepositoryImpl extends RepositoryImpl<Long, Student>  implements StudentRepository   {

}
