package ormdemo.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ormdemo.demo.model.Student;

@Repository
public interface StudentRepo extends JpaRepository<Student,Integer> {


}
