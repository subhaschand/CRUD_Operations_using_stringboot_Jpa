package ormdemo.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ormdemo.demo.model.Student;
import ormdemo.demo.repository.StudentRepo;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    StudentRepo studentRepo;
    public List<Student> getAllStudent() {

        return studentRepo.findAll();
    }

    public void addStudent(Student student) {

        studentRepo.save(student);
    }

    public Student getStudentById(int rno) {

        return studentRepo.findById(rno).orElse(new Student());
    }

    public void updateStudnet(Student student) {
        studentRepo.save(student);
    }

    public void deleteStudentById(int rno) {

        studentRepo.deleteById(rno);
    }
}
