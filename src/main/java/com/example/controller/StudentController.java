package com.example.controller;

import com.example.entity.Student;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping
public class StudentController {

    //Create a Student Object and Return It as JSON Formate

    @GetMapping("ank")
    public Student getStudent() {
        Student student = new Student("Ankan", 1, "Das");
        return student;
    }

    //Create all Student Object and Return It as JSON Formate
    @GetMapping("StudentsArray")
    public Student[] getStudentAllByArray() {
        Student sts[] = {
                new Student("Ankan", 1, "Das"),
                new Student("Asmit", 2, "Dan"),
                new Student("Soumi", 3, "Bose"),
                new Student("Abhirup", 4, "Das"),
                new Student("Sharanaya", 5, "Chatterjee")

        };
        return sts;
    }

    //Create all Student Object and Return It as JSON Formate
    @GetMapping("StudentsStream")
    public List<Student> getStudentAllStream() {
        List<Student> lst = List.of(
                new Student("Ankan", 1, "Das"),
                new Student("Asmit", 2, "Dan"),
                new Student("Soumi", 3, "Bose"),
                new Student("Abhirup", 4, "Das"),
                new Student("Sharanaya", 5, "Chatterjee")
        );
        return takeAndGive(lst);
    }

    //Bussiness Method
    public List<Student> takeAndGive(List<Student> lst)
    {

        return lst.stream().filter((Student d) -> d.getId() > 2).toList();
    }

    //Request Parameter (name=Ankan&title=Das)
    //http://localhost:9090/Studentsname=Ankan&title=Das
    //QUERY PARAMETER

//    //http://localhost:9090/Students?id=100?//Query String
//    @GetMapping("Students/Query")
//    public Student studentRequestVariable(@RequestParam int id,@RequestParam String firstname,@RequestParam String lastname)
//    {
//        return new Student(firstname,id,lastname);
//
//    }

//        //By List
//
//        return List.of(
//                new Student("Ankan", 1, "Das"),
//                new Student("Asmit", 2, "Dan"),
//                new Student("Soumi", 3, "Bose"),
//                new Student("Abhirup", 4, "Das"),
//                new Student("Sharanaya", 5, "Chatterjee")
//        );


    //URI Template Variable
    @GetMapping("/students/{id}/{name}/{title}")
    public Student getStudentById(@PathVariable int id,
                                  @PathVariable String name,
                                  @PathVariable String title) {
        return new Student(name,id,title);
    }
}