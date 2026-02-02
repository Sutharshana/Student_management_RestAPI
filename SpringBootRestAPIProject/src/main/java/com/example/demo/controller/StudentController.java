//to create rest points/end points
package com.example.demo.controller; //package com.sjprogramming.restapi.controller;

import java.util.List; //Imports List to store multiple students.

import org.springframework.beans.factory.annotation.Autowired; //Used to automatically inject dependencies (no need to create objects manually).
import org.springframework.http.HttpStatus; //Used to send HTTP status codes (like 200, 201, 204) along with response data.
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;//Imports Spring annotations like @GetMapping, @PostMapping, etc.
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;

@RestController
public class StudentController {//This class handles REST API requests and returns JSON responses.”
	
	@Autowired /*Spring automatically creates and injects StudentRepository so you can use DB methods like:

findAll()

findById()

save()

delete()*/
	StudentRepository repo;
	//get all the students 
	//localhost:8080/students
	@GetMapping("/students")
	public List<Student> getAllStudents(){
		 List<Student> students = repo.findAll();//fetch all students
		  return students;
	}
	
	//localhost:8080/students/1
	@GetMapping("/students/{id}")
	public Student getStudent(@PathVariable int id) {
		Student student = repo.findById(id).get();
		
		return student;
		
	}
	
	/*@PostMapping("/student/add")
	public void createStudent(@RequestBody Student student) {
	    repo.save(student);
	}*/

	@PostMapping("/student/add")
	public ResponseEntity<Student>createStudent(@RequestBody Student student) {
		Student newStudent = repo.save(student);//save added student
		return ResponseEntity.status(HttpStatus.CREATED).body(newStudent);
	}
	
	
	@PutMapping("/student/update/{id}")
	public Student updateStudents(@PathVariable int id) {
	   Student student = repo.findById(id).get();
	   student.setName("poonam");//update name 
	   student.setPercentage(92);
	   repo.save(student);//need to save in table
	   return student;
		
	}
	@DeleteMapping("/student/delete/{id}")
	@ResponseStatus(code = HttpStatus.NO_CONTENT)
	public void removeStudent(@PathVariable int id) {
		Student student = repo.findById(id).get();
		repo.delete(student); //Returns 204 NO CONTENT (success, no body)
	}

}