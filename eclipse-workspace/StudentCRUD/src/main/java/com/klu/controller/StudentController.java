package com.klu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klu.model.Student;
import com.klu.service.StudentService;

@RestController
@CrossOrigin
public class StudentController {

 @Autowired
 StudentService service;

 @GetMapping("/students")
 public List<Student> getStudents(){
  return service.getStudents();
 }

 @PostMapping("/students")
 public Student addStudent(@RequestBody Student s){
  return service.addStudent(s);
 }

 @DeleteMapping("/students/{id}")
 public void deleteStudent(@PathVariable int id){
  service.deleteStudent(id);
 }

 @PutMapping("/students/{id}")
 public Student updateStudent(@PathVariable int id,@RequestBody Student s){
  return service.updateStudent(id,s);
 }
}