package com.example.crudSpringBootDemo.controller;

import com.example.crudSpringBootDemo.entity.Student;
import com.example.crudSpringBootDemo.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {
     private  StudentService studentService;
      public StudentController(StudentService studentService){

          this.studentService= studentService;
      }



    @PostMapping("/create")
    public ResponseEntity<Student> createStudent(@RequestBody Student student){

        Student  createStudent =studentService.createStudent(student);
       // return ResponseEntity.status(203).body(createStudent) ;
         return ResponseEntity.status(HttpStatus.CREATED)
                 .body(createStudent);

    }
    @GetMapping("/get/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable Long id) {
        Student studentResp = studentService.getStudent(id);

        if (studentResp == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(studentResp);
    }
    @GetMapping("/getAll")
    public ResponseEntity<List<Student>> getAllStudent() {
        List<Student> studentList = studentService.getAllStudent();

        if (studentList.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(studentList);
    }
     @PutMapping("/update/{id}")
     public ResponseEntity<Student> updateStudent(@PathVariable Long id,
                                                  @RequestBody Student studentReq) {
         Student studentResp = studentService.updateStudent(id,studentReq);

         if (studentResp == null) {
             return ResponseEntity.notFound().build();
         }

         return ResponseEntity.ok(studentResp);
     }
     @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id){
           Boolean isDelete= studentService.deleteStudent(id);
            if(!isDelete){
                 return ResponseEntity.notFound().build();
            }
             return ResponseEntity.ok("Record deleted");

     }
      @PatchMapping("/delete-soft/{id}")
     public ResponseEntity<String> deleteStudentSoftly (@PathVariable Long id){
         Boolean isDelete= studentService.deleteStudentSoftly(id);
          if( !isDelete){
               return  ResponseEntity.notFound().build();

          }
           return ResponseEntity.ok("Record delete");
      }

}
