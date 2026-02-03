package com.tnsif.springjpa;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource(path="student")

public interface StudentApplication extends JpaRepository<StudentSample, Long>{

	List<StudentSample> findByDept(String dept);
	
}
