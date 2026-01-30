package com.example.DAO;
 
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
 
import com.example.entity.StudentEntity;
 
@Repository
public interface StudentDAO extends JpaRepository<StudentEntity, Integer>{
	public StudentEntity findByFirstname(String fname);
	public StudentEntity findByFirstnameAndLastname(String fname,String lname);
	@Query(name="StudentEntity.findByPattern",nativeQuery=false)
	public List<StudentEntity> findPattern(@Param("n1") String n1);
	
	@Query(value="select upper(firstname),upper(lastname) from studentdetails",nativeQuery=true)
	public List<String[]> getallname();
}     