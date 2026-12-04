package com.example.crudSpringBootDemo.service;

import com.example.crudSpringBootDemo.entity.Student;
import com.example.crudSpringBootDemo.repository.StudentRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
     private StudentRepository studentRepository;
      public StudentService ( StudentRepository studentRepository){
           this.studentRepository=studentRepository;
      }


     public Student createStudent(Student studentReq){
         // business logic
          // store  to db
          studentReq.setDeleted(false);
         Student studentResp=studentRepository.save(studentReq);
          return studentResp;
     }
      public Student getStudent(Long id){
            Optional<Student> studentResp= studentRepository.findByIdAndDeletedIsFalse(id);
           if( studentResp.isPresent()){
                return studentResp.get();
           }
            return null;


      }
      // Select *from student where id =1  and deleted = false;
    //findByIdAndDeletedFalse

      public List<Student> getAllStudent(){
          List<Student> studentList= studentRepository.findByDeletedIsFalse();
           return studentList;

      }
       public Student updateStudent(Long id, Student studentReq){
           Optional<Student> exitingStudent = studentRepository.findByIdAndDeletedIsFalse(id);
            if(exitingStudent.isEmpty()){
                 return null;
            }
             Student  studentToSave= exitingStudent.get();
            studentToSave.setName(studentReq.getName());
             studentToSave.setRollNo(studentReq.getRollNo());
              studentToSave.setAge(studentReq.getAge());
               studentToSave.setEmail(studentReq.getEmail());
               studentToSave.setSubject(studentReq.getSubject());

                studentToSave.setDeleted(false);
               return   studentRepository.save(studentToSave);

       }
        public  Boolean deleteStudent(Long id){
           Boolean isStudent =studentRepository.existsById(id);
            if(!isStudent) return false;
            studentRepository.deleteById(id);
             return true;
        }
         public Boolean deleteStudentSoftly(Long id){
           Optional<Student> exitingStudent= studentRepository.findByIdAndDeletedIsFalse(id);
            if( exitingStudent.isEmpty()){
                 return false;
            }
              Student studentToSave =exitingStudent.get();
            studentToSave.setDeleted(true);
             studentRepository.save(studentToSave);
              return true;
      }
}
