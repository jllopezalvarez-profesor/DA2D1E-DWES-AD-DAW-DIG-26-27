package es.dwes.jllopezalvarez.school.web.commandlinerunners;

import es.dwes.jllopezalvarez.school.common.entities.Student;
import es.dwes.jllopezalvarez.school.common.services.StudentService;
import net.datafaker.Faker;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Locale;
import java.util.Random;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

@Component
public class InitStudentsCommandLineRunner implements CommandLineRunner {
    private final Faker faker = new Faker(Locale.forLanguageTag("es"), new Random(100));
    private final StudentService studentService;

    public InitStudentsCommandLineRunner(StudentService studentService) {
        this.studentService = studentService;
    }

    @Override
    public void run(String... args) throws Exception {

        for (int i = 0; i < 10; i++) {
            studentService.save(this.createRandomStudent());
        }


    }

    private Student createRandomStudent() {
        return Student.builder()
                .studentId((long) faker.number().numberBetween(1,1000)) // Al cambiar a genéricos asignamos aquí un id random
                .documentId(faker.idNumber().valid())
                .firstName(faker.name().firstName())
                .lastName(faker.name().lastName())
                .birthDate(faker.timeAndDate().birthday(18, 50))
                .createdAt(LocalDate.ofInstant(
                        faker.timeAndDate().past(30, TimeUnit.DAYS), ZoneId.systemDefault()))
                .imageUrl("")
                .build();
    }
}
