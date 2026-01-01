package Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Model.Student;
import Service.StudentService;
import antlr.collections.List;

@RestController
@RequestMapping("/students")
public class StudentController {

  
    @Autowired
    private StudentService studentService;

    
    @PostMapping
    public String createStudent(@RequestBody Student student) {
        studentService.save(student);
        return "Student created  .";
    }

 
    @GetMapping
    public List getAllStudents() {
        return (List) studentService.getAll();
    }

   
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return studentService.getById(id);
    }

   
    @PutMapping("/{id}")
    public String updateStudent(@PathVariable Long id, @RequestBody Student student) {
        Student updated = studentService.update(id, student);
        return (updated != null) ? "Student updated." : "Student not found.";
    }

    
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {
        studentService.delete(id);
        return "Student deleted.";
    }
}
