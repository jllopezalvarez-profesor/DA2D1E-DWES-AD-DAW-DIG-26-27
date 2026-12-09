package es.dwes.jllopezalvarez.school.web.controllers;

import es.dwes.jllopezalvarez.school.common.services.TeacherService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/teachers")
public class TeacherController {
    private final TeacherService teacherService;

    public TeacherController(TeacherService teacherService) {
        this.teacherService = teacherService;
    }

    @GetMapping({"", "/"})
    public ModelAndView findAll(){
        ModelAndView modelAndView = new ModelAndView("teachers/list");
        modelAndView.addObject("teachers", teacherService.findAll() );
        return modelAndView;
    }
}
