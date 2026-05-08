package com.karthi.springsms11.repo;

import com.karthi.springsms11.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepo extends JpaRepository<Student,Integer> {
}
