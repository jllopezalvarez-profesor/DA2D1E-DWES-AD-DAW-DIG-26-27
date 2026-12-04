package es.dwes.jllopezalvarez.school.web.controllers;

import es.dwes.jllopezalvarez.school.common.entities.Student;
import es.dwes.jllopezalvarez.school.common.services.StudentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import java.util.Optional;

@Controller
@RequestMapping("students")
public class StudentController {

    private final StudentService studentService;
    private final Logger log = LoggerFactory.getLogger(StudentController.class);

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // Esto sería /students o /students/
    @GetMapping({"", "/"})
    public ModelAndView findAll() {
        ModelAndView modelAndView = new ModelAndView("students/list");
        modelAndView.addObject("students", studentService.findAll());
        log.info("Se ha llamado con éxito al servicio de estudiantes.");
        return modelAndView;
    }

    // Esto sería /students/1, /students/345 ...
    // @GetMapping("/{studentId}/{nombre}/{apellido}")
    @GetMapping("/{studentId}/**")
    public ModelAndView findById(@PathVariable long studentId) {
        ModelAndView modelAndView = new ModelAndView("students/detail");

        Optional<Student> studentOptional = studentService.findById(studentId);

        modelAndView.addObject("student", studentOptional.orElse(null));

        modelAndView.addObject("controllerMethod", "findById - con long");

        return modelAndView;
    }



    // Esto es /students/detail?studentId=10
    @GetMapping("/detail")
    public ModelAndView findByIdQueryString(@RequestParam(required = false) Long studentId) {
        ModelAndView modelAndView = new ModelAndView("students/detail");

        Optional<Student> studentOptional = studentService.findById(studentId);

        modelAndView.addObject("student", studentOptional.orElse(null));

        modelAndView.addObject("controllerMethod", "findByIdQueryString");

        return modelAndView;
    }



    // Esto sería /students/1, /students/345 ...
//    @GetMapping("/{studentId}")
//    public ModelAndView findById(@PathVariable String studentId) {
//        ModelAndView modelAndView = new ModelAndView("students/detail");
//
//        modelAndView.addObject("student", null);
//
//        modelAndView.addObject("controllerMethod", "findById - con string");
//
//        return modelAndView;
//    }

}
