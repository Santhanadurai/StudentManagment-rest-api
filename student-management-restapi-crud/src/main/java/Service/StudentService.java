package Service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import Model.Student;
import Respository.StudentRepository;




@Service
public class StudentService {

    @Autowired
    private StudentRepository repo;

    // Save student
    public void save(Student s) {
        repo.save(s);
    }

    // Get all students
    public List getAll() {
        return repo.findAll();
    }

    // Get student by ID
    public Student getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    // Update student
    public Student update(Long id, Student updatedStudent) {
        return repo.findById(id).map(student -> {
            student.setName(updatedStudent.getName());
            student.setEmail(updatedStudent.getEmail());
            student.setAge(updatedStudent.getAge());
            return repo.save(student);
        }).orElse(null);
    }

    // Delete student
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
