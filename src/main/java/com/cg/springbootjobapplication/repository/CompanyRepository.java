package com.cg.springbootjobapplication.repository;

import com.cg.springbootjobapplication.model.Company;
import com.cg.springbootjobapplication.model.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CompanyRepository extends JpaRepository<Company, Long> {
}
