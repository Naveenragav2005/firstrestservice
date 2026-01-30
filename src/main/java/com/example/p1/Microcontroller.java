package com.example.p1;

import java.util.List;
import java.util.Optional;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
 
import com.example.DAO.StudentDAO;
import com.example.entity.StudentEntity;
 
import jakarta.annotation.PostConstruct;
 
@Component("c1Controller")
@RestController
@RequestMapping("c1")
public class Microcontroller {
	private static final Logger log = Logger.getLogger(Microcontroller.class);
	@Autowired
	StudentDAO dao;
	@GetMapping("/m")
	public ResponseEntity<String> f1() {
		log.info("inside f1");
		return new ResponseEntity<String>("Welcome to spring test services",HttpStatus.OK);
	}
	
	@GetMapping("/student")
	public List<StudentEntity> f2() {
		return dao.findAll();
	}
	
	@GetMapping("/student/{id}")
	public Optional<StudentEntity> f3(@PathVariable int id) {
 
		try {
			Optional<StudentEntity> ob=dao.findById(id);
			if(ob.isEmpty()) {
				throw new Exception("Id not found");
			}
			return ob;
		} catch (Exception e) {
			// TODO: handle exception
			return Optional.empty();
		}
	}
	
	@GetMapping("/student1/{fname}")
	public ResponseEntity<StudentEntity> f4(@PathVariable String fname) {
 
		try {
			
			StudentEntity ob=dao.findByFirstname(fname);
			if(ob == null) {
				throw new Exception("Id not found");
			}
			return new ResponseEntity<StudentEntity>(ob,HttpStatus.OK);
		} catch (Exception e) {
			return ResponseEntity.notFound().build();
		}
			
		
	}
	
	@GetMapping("/student2/{fname}/{lname}")
	public ResponseEntity<StudentEntity> f5(@PathVariable String fname,@PathVariable String lname) {
 
		try {
			
			StudentEntity ob=dao.findByFirstnameAndLastname(fname,lname);
			if(ob == null) {
				throw new Exception("Id not found");
			}
			return new ResponseEntity<StudentEntity>(ob,HttpStatus.OK);
		} catch (Exception e) {
			return ResponseEntity.notFound().build();
		}
	}
		
		@PostMapping("/addstudent")
		public ResponseEntity<String> f6(@RequestBody StudentEntity ob) {
 
			try {
				dao.save(ob);
				return  new ResponseEntity<String>("Record has been successfully added",HttpStatus.OK);
			} catch (Exception e) {
				return  new ResponseEntity<String>(e.getMessage(),HttpStatus.BAD_REQUEST);
			}
		
	}
		
		
		@DeleteMapping("/deletestudent/{id}")
		public ResponseEntity<String> f7(@PathVariable Integer id)
		{ try {
			if (dao.existsById(id))
			{
				dao.deleteById(id); return new ResponseEntity<>("Record deleted", HttpStatus.OK);
				}
			else {
				return new ResponseEntity<>("Record not found", HttpStatus.NOT_FOUND);
				}
			} catch (Exception e) {
				return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
			}
		}
		
		
		@PutMapping("/updatestudent")
		public ResponseEntity<String> f8(@RequestBody StudentEntity ob) {
			
 
			try {
				if(!dao.existsById(ob.getStudid())) {
					return new ResponseEntity<>("Record not found", HttpStatus.NOT_FOUND);
					
				}
				dao.save(ob);
				return  new ResponseEntity<String>("Record has been successfully added",HttpStatus.OK);
			} catch (Exception e) {
				return  new ResponseEntity<String>(e.getMessage(),HttpStatus.BAD_REQUEST);
			}
		
		}
	
		@GetMapping("/bypattern/{str}")
			public List<StudentEntity> f9(@PathVariable String str) {
				return dao.findPattern(str+ "%");
			}
			
		@GetMapping("/getstudentcase")
		public List<String[]> f10() {
			return dao.getallname();
		}
		
}
	

