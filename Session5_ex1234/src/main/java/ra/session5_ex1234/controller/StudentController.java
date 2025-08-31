package ra.session5_ex1234.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ra.session5_ex1234.model.Student;
import ra.session5_ex1234.service.StudentService;

import java.util.List;

@Controller

@RequestMapping("/StudentController")

public class StudentController {
    @Autowired
    private StudentService studentService;
    @GetMapping("/findAll")
    public String findAll(Model model) {
        List<Student> listStudents = studentService.findAll();
        model.addAttribute("listStudents", listStudents);
        return "StudentList";
    }

    @GetMapping("/initCreate")
    public String initCreate(Model model) {
        Student student = new Student();
        model.addAttribute("student", student);
        return "addStudent";
    }

    @PostMapping("/create")
    public String create(Student student) {
        boolean result = studentService.create(student);
        if (result) {
            return "redirect:findAll";
        } else {
            return "error";
        }
    }

    @GetMapping("initUpdate")
    public String initUpdate(Model model, int id) {
        Student student = studentService.findById(id);
        model.addAttribute("student", student);
        return "updateStudent";
    }

    @PostMapping("updateStudent")
    public String updateStudent(Student student) {
        boolean result = studentService.update(student);
        if (result) {
            return "redirect:findAll";
        } else {
            return "error";
        }
    }

    @GetMapping("/delete")
    public String delete(int id) {
        boolean result = studentService.delete(id);
        if (result) {
            return "redirect:findAll";
        } else {
            return "error";
        }
    }

    @GetMapping
    public String listStudent (@RequestParam (required = false, name = "search") String search,
                               @RequestParam (required = false, name = "sort" , defaultValue = "ASC") String sort,
                               Model model) {
        List<Student> students = studentService.FindAll(search, sort);
        model.addAttribute("students", students);
        model.addAttribute("sort", sort);
        model.addAttribute("search", search);
        return "StudentList";
    }
}
