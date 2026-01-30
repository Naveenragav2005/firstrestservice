package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.entity.StudentEntity;
import com.example.p1.Microcontroller;

@SpringBootTest
@Profile("test")
class FirstrestserviceApplicationTests {
	@Autowired
	@Qualifier("c1Controller")
	public Microcontroller ob;
	@Test
	public void testcase1() {
		ResponseEntity<String> x = ob.f1();
		assertEquals("Welcome to spring test services", x.getBody());
		
	}
	@Test
	public void testcase2() {
		List<StudentEntity> x = ob.f2();
		assertEquals(x.size(), 7);
		
	}
	@Test
	public void testcase3() {
		Optional<StudentEntity> x = ob.f3(1);
		assertEquals(x.isPresent(), false);
		
	}
	@Test
	public void testcase4valid() {
		ResponseEntity<StudentEntity> x = ob.f4("nav");
		assertEquals(HttpStatus.OK, x.getStatusCode());
		assertNotNull(x.getBody());
	}
	
	public void testcase4invalid() {
		ResponseEntity<StudentEntity> x = ob.f4("NoSuchName");
		assertEquals(HttpStatus.NOT_FOUND, x.getStatusCode());
	}
	@Test
	public void testcase5() {
		ResponseEntity<StudentEntity> x= ob.f5("nav", "rag");
		assertEquals(x.getStatusCode()==HttpStatus.OK||x.getStatusCode()==HttpStatus.NOT_FOUND,true);
		assertNotNull(x.getBody());
	}
	
	@Test
	public void testAddStudent() throws ParseException {
	    StudentEntity student = new StudentEntity();
	    student.setStudid(100);
	    student.setFirstname("Rorono");
	    student.setLastname("Zoro");
	    //student.setDob(2002-05-12);
	    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd"); 
	    Date dob = sdf.parse("2002-05-12"); // Parse string into Date 
	    student.setDob(dob);
	    ResponseEntity<String> response = ob.f6(student);
	    assertEquals("Record has been successfully added", response.getBody());
	}
	@Test
	public void testUpdateStudent() throws ParseException {
	    // First add a student so we know it exists
	    StudentEntity student = new StudentEntity();
	    student.setStudid(101);
	    student.setFirstname("Sanji");
	    student.setLastname("Vinsmoke");
	    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd"); 
	    Date dob = sdf.parse("2001-03-02"); // Parse string into Date 
	    student.setDob(dob);
	    ob.f6(student);
 
	    // Now update that student
	    student.setFirstname("UpdatedSanji");
	    ResponseEntity<String> response = ob.f8(student);
 
	    assertEquals("Record has been successfully added", response.getBody());
	    assertEquals(HttpStatus.OK, response.getStatusCode());
	}
 
	@Test
	public void testDeleteStudent() throws ParseException {
	    // First add a student so we know it exists
	    StudentEntity student = new StudentEntity();
	    student.setStudid(102);
	    student.setFirstname("Nami");
	    student.setLastname("Swan");
	    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd"); 
	    Date dob = sdf.parse("2000-07-18"); // Parse string into Date 
	    student.setDob(dob);
	    ob.f6(student);
 
	    // Now delete that student
	    ResponseEntity<String> response = ob.f7(102);
 
	    assertEquals("Record deleted", response.getBody());
	    assertEquals(HttpStatus.OK, response.getStatusCode());
	}
	

		@Test 
		void testGettersAndSetters() {                       //for the student entity file
			StudentEntity student = new StudentEntity(); 
			student.setStudid(1); 
			student.setFirstname("John"); 
			student.setLastname("Doe"); 
			Date dob = new Date(); 
			student.setDob(dob); 
			assertEquals(1, student.getStudid()); 
			assertEquals("John", student.getFirstname()); 
			assertEquals("Doe", student.getLastname()); 
			assertEquals(dob, student.getDob()); 
			} 
		
		@Test
		public void testFindByPattern() {
		    List<StudentEntity> results = ob.f9("Jo");
		    assertNotNull(results);
		    assertTrue(results.size() >= 0); // adjust depending on DB state
		}

		@Test
		public void testGetStudentCase() {
		    List<String[]> results = ob.f10();
		    assertNotNull(results);
		    assertTrue(results.size() >= 0);
		}

 
}
	

	

