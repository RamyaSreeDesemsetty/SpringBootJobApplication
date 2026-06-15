package com.cg.springbootjobapplication.service;

import com.cg.springbootjobapplication.exception.APIException;
import com.cg.springbootjobapplication.exception.ResourceNotFoundException;
import com.cg.springbootjobapplication.model.Company;
import com.cg.springbootjobapplication.payload.CompanyDTO;
import com.cg.springbootjobapplication.repository.CompanyRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class CompanyServiceImpl implements CompanyService{

    @Autowired
    private CompanyRepository companyRepository;

    @Autowired
    private ModelMapper modelMapper;
    @Override
    public List<CompanyDTO> getAllCompanies() {
        List<Company> companies =  companyRepository.findAll();
        List<CompanyDTO>  companyDTOS = companies.stream().map(company->modelMapper.map(company,CompanyDTO.class)).toList();
        return companyDTOS;

    }

    @Override
    public CompanyDTO createCompany(CompanyDTO companyDTO) {
        Company company = modelMapper.map(companyDTO,Company.class);
        Company saveCompany = companyRepository.save(company);
        return modelMapper.map(saveCompany,CompanyDTO.class);
    }

    @Override
    public CompanyDTO getCompany(Long companyId) {
        Company company = companyRepository.findById(companyId).orElseThrow(()-> new ResourceNotFoundException(" The Company with "+companyId+" not found."));
        return modelMapper.map(company,CompanyDTO.class);
    }

    @Override
    public CompanyDTO updateCompany(Long companyId, CompanyDTO companyDTO) {
        Company existsFromDB = companyRepository.findById(companyId).orElseThrow(()-> new ResourceNotFoundException(" The Company with id "+companyId+" was not found."));
            Company company = modelMapper.map(companyDTO, Company.class);
            existsFromDB.setCompanyName(company.getCompanyName());
            existsFromDB.setCompanyDescription(company.getCompanyDescription());
            existsFromDB.setJobs(company.getJobs());

        Company updateCompany =companyRepository.save(existsFromDB);

        return modelMapper.map(updateCompany,CompanyDTO.class);
    }

    @Override
    public String deleteCompany(Long companyId) {
        Company company = companyRepository.findById(companyId).orElseThrow(()-> new ResourceNotFoundException(" The Company with id "+companyId+" was not found."));

        companyRepository.delete(company);
        return "Company deleted successfully";
    }
}
