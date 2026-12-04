package com.example.crudSpringBootDemo.repository;

import com.example.crudSpringBootDemo.entity.Student;
import com.example.crudSpringBootDemo.service.StudentService;
import org.hibernate.dialect.sequence.SQLServer16SequenceSupport;
import org.springframework.data.domain.Example;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

//@Repository
public   interface StudentRepository extends JpaRepository<Student,Long> {

Optional<Student> findByIdAndDeletedIsFalse(Long id);


    List<Student> findByDeletedIsFalse();

    // findBy + fieldName + condition
}
