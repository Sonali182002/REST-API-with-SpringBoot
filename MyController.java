package com.springrest.springrest.controller;
import java.util.List;

//import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.*;
import com.springrest.springrest.entities.Course;
import com.springrest.springrest.services.courseService;

@RestController
//REST= representational state transfer(isme data json or XML ke form me data bhejte h 
public class MyController {
// ye order lega, (front person), present at presentation layer, if user will request something,
	// that request firstly and foremostly will be handled by the controller 
	// that is this this class 
	// @controller this annotation will tell the spring boot that this is controller which will handle the request of user
	@Autowired
	private courseService courseService;
	
	
	
	
	@GetMapping("/home")
	public String home() {
		return " home page";
	}
	
	
	// get the courses
	
	@GetMapping("/courses")
	public List<Course> getCourses()
	{
	  	return this.courseService.getCourses();
		
	}
	@GetMapping("/courses/{courseId}")
	public Course getCourse(@PathVariable String courseId) {
		return this.courseService.getCourse(Long.parseLong(courseId));
	}
	
	@PostMapping("/courses")
	public Course addCourse(@RequestBody Course course) {
		 
		return this.courseService.addCourse(course);
	}
	
}
