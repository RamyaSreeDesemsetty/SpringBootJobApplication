package com.cg.springbootjobapplication.service;

import com.cg.springbootjobapplication.model.Company;
import com.cg.springbootjobapplication.payload.CompanyDTO;
import com.cg.springbootjobapplication.payload.JobDTO;

import java.util.List;


public interface CompanyService {

    List<CompanyDTO> getAllCompanies();

    CompanyDTO createCompany(CompanyDTO companyDTO);

    CompanyDTO getCompany(Long companyId);

    CompanyDTO updateCompany(Long companyId,CompanyDTO companyDTO);

    String deleteCompany(Long companyId);
}
