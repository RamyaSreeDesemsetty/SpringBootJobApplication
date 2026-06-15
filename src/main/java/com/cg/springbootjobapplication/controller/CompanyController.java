package com.cg.springbootjobapplication.controller;

import com.cg.springbootjobapplication.model.Company;
import com.cg.springbootjobapplication.payload.CompanyDTO;
import com.cg.springbootjobapplication.service.CompanyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/company")
public class CompanyController {

    @Autowired
    private CompanyService companyService;

    @GetMapping("/allcompanies")
    public ResponseEntity<List<CompanyDTO>> getAllCompanies(){
        return new ResponseEntity<>(companyService.getAllCompanies(), HttpStatus.OK);
    }

    @PostMapping("/create")
    public ResponseEntity<CompanyDTO> createCompany(@RequestBody CompanyDTO companyDTO){
        return new ResponseEntity<>(companyService.createCompany(companyDTO),HttpStatus.CREATED);
    }

    @GetMapping("/getCompany/{companyId}")
    public ResponseEntity<CompanyDTO> getCompany(@PathVariable Long companyId){
        return new ResponseEntity<>(companyService.getCompany(companyId),HttpStatus.OK);
    }

    @PutMapping("/update/{companyId}")
    public ResponseEntity<CompanyDTO> updateCompany(@PathVariable Long companyId,@RequestBody CompanyDTO companyDTO){
        return new ResponseEntity<>(companyService.updateCompany(companyId,companyDTO),HttpStatus.CREATED);
    }

    @DeleteMapping("/delete/{companyId}")
    public ResponseEntity<String> deleteCompany(@PathVariable Long companyId){
        return new ResponseEntity<>(companyService.deleteCompany(companyId),HttpStatus.OK);
    }

}
