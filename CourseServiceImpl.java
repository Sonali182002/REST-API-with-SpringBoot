package com.springrest.springrest.services;

import java.util.*;

import org.springframework.stereotype.Service;

import com.springrest.springrest.entities.Course;

@Service
public class CourseServiceImpl implements courseService {

	
	List<Course> list;
	public CourseServiceImpl() {
		list=new ArrayList<>();
		list.add(new Course(1,"java","basci course"));
		list.add(new Course(2,"Springboot","basci course"));
		}
	 
	@Override
	public List<Course> getCourses() {
		
		return list;
	}

	@Override
	public Course getCourse(long courseId) {
		 Course c=null;
		 for(Course course:list) {
			 if(course.getId()==courseId) {
				 c=course;
				 break;
			 }
		 }
		 
		return c;
	}

	@Override
	public Course addCourse(Course course) {
		list.add(course);
		return course;
	}

	
	
	
}
