package com.klu.coursecrud;

import java.util.*;
import org.springframework.stereotype.Service;
import com.klu.coursecrud.model.Course;

@Service
public class CourseService {

    List<Course> list = new ArrayList<>();

    public Course addCourse(Course c){
        list.add(c);
        return c;
    }

    public List<Course> getAll(){
        return list;
    }

    public Course getById(int id){
        return list.stream()
                .filter(x -> x.getCourseId()==id)
                .findFirst().orElse(null);
    }

    public Course updateCourse(int id, Course c){
        Course old = getById(id);
        if(old!=null){
            old.setTitle(c.getTitle());
            old.setDuration(c.getDuration());
            old.setFee(c.getFee());
        }
        return old;
    }

    public boolean deleteCourse(int id){
        return list.removeIf(x -> x.getCourseId()==id);
    }

    public List<Course> search(String title){
        List<Course> res = new ArrayList<>();
        for(Course c:list){
            if(c.getTitle().equalsIgnoreCase(title))
                res.add(c);
        }
        return res;
    }
}