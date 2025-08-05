package ormdemo.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import ormdemo.demo.model.Student;
import ormdemo.demo.service.StudentService;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    StudentService studentService;
    @GetMapping("/students")

    public List<Student> getAllStudent(){

        return studentService.getAllStudent();
    }
    @GetMapping("/students/{rno}")
    public Student getStudentById(@PathVariable("rno") int rno){
        return studentService.getStudentById(rno);
    }

    @PostMapping("/students")

    public String addStudent(@RequestBody Student student){
        studentService.addStudent(student);
        return "Added..Successfully";
    }

    @PutMapping("/students")

    public  String updateStudent(@RequestBody Student student){
        studentService.updateStudnet(student);
        return "Updated..Succesfull";
    }
    @DeleteMapping("/students/{rno}")

    public String deleteStudentById(@PathVariable int rno){

        studentService.deleteStudentById(rno);
        return "Deleted..Succesfully";
    }


}
