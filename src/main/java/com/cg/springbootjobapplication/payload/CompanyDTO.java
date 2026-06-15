package com.cg.springbootjobapplication.payload;

import com.cg.springbootjobapplication.model.Job;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;


    @Data
    @NoArgsConstructor
    @AllArgsConstructor
public class CompanyDTO {


        private Long companyId;

        private String companyName;

        private String companyDescription;


}
