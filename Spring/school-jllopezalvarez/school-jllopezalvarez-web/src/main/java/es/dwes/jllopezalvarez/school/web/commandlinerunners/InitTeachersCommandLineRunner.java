package es.dwes.jllopezalvarez.school.web.commandlinerunners;

import es.dwes.jllopezalvarez.school.common.entities.Teacher;
import es.dwes.jllopezalvarez.school.common.services.TeacherService;
import net.datafaker.Faker;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.TimeUnit;

@Component
public class InitTeachersCommandLineRunner implements CommandLineRunner {
    private final Faker faker = new Faker(Locale.forLanguageTag("es"), new Random(100));
    private final TeacherService teacherService;

    public InitTeachersCommandLineRunner(TeacherService teacherService) {
        this.teacherService = teacherService;
    }


    @Override
    public void run(String... args) throws Exception {

        for (int i = 0; i < 10; i++) {
            teacherService.save(this.createRandomTeacher());
        }


    }

    private Teacher createRandomTeacher() {
        return Teacher.builder()
                .teacherId(faker.idNumber().valid())
                .firstName(faker.name().firstName())
                .lastName(faker.name().lastName())
                .build();
    }
}
