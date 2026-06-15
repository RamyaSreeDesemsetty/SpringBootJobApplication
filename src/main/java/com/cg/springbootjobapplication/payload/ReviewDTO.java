package com.cg.springbootjobapplication.payload;

import com.cg.springbootjobapplication.model.Company;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReviewDTO {

    private Long reviewId;

    private String reviewTitle;

    private String reviewDescription;
    private double rating;

    private Company company;
}
