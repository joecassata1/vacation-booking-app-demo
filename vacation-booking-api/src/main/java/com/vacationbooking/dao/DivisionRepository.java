package com.vacationbooking.dao;

import com.vacationbooking.entities.Division;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.data.jpa.repository.JpaRepository;

@CrossOrigin("http://localhost:4200")
@RepositoryRestResource
public interface DivisionRepository extends JpaRepository<Division, Long> {
}
