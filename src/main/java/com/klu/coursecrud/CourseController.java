package com.klu.coursecrud;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.klu.coursecrud.model.Course;
import com.klu.coursecrud.service.CourseService;

@RestController
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    CourseService service;

    @PostMapping
    public ResponseEntity<?> add(@RequestBody Course c){
        return new ResponseEntity<>(service.addCourse(c),HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Course>> all(){
        return new ResponseEntity<>(service.getAll(),HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable int id){
        Course c = service.getById(id);
        if(c==null)
            return new ResponseEntity<>("Course Not Found",HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(c,HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable int id,@RequestBody Course c){
        Course res = service.updateCourse(id,c);
        if(res==null)
            return new ResponseEntity<>("Update Failed",HttpStatus.BAD_REQUEST);
        return new ResponseEntity<>(res,HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable int id){
        boolean flag = service.deleteCourse(id);
        if(!flag)
            return new ResponseEntity<>("Delete Failed",HttpStatus.NOT_FOUND);
        return new ResponseEntity<>("Deleted Successfully",HttpStatus.OK);
    }

    @GetMapping("/search/{title}")
    public ResponseEntity<List<Course>> search(@PathVariable String title){
        return new ResponseEntity<>(service.search(title),HttpStatus.OK);
    }
}