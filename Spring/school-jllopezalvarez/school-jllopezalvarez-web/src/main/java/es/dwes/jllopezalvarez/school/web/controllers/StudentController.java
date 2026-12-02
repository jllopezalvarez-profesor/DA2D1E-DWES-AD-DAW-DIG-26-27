package es.dwes.jllopezalvarez.school.web.controllers;

import es.dwes.jllopezalvarez.school.common.services.StudentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("students")
public class StudentController {

    private final StudentService studentService;
    private final Logger log = LoggerFactory.getLogger(StudentController.class);

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping({"", "/"})
    public ModelAndView findAll() {
        ModelAndView modelAndView = new ModelAndView("students/list");
        modelAndView.addObject("students", studentService.findAll());
        log.info("Se ha llamado con éxito al servicio de estudiantes.");
        return modelAndView;
    }


}
