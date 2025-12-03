package com.mongo.MongoDBConnection.Controller;

import com.mongo.MongoDBConnection.Model.Student;
import com.mongo.MongoDBConnection.Repository.StudentRepository;
import com.mongo.MongoDBConnection.Service.StudentService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class MyController {
    @Autowired
    private StudentService studentService;

    @Autowired
    StudentRepository studentRepository;

    @PostMapping("/add")
    public Student addStudent(@RequestBody Student student) {
        return studentService.saveStudent(student);
    }

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable String id) {
        return studentService.getStudentById(id);
    }

    @GetMapping("/all")
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable ObjectId id, @RequestBody Student student) {
        return studentService.updateStudent(id, student);
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable ObjectId id) {
        studentService.deleteStudent(id);
        return "Student with id " + id + " deleted successfully";
    }
}
