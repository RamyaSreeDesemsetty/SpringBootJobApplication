package com.cg.springbootjobapplication.service;

import com.cg.springbootjobapplication.payload.CompanyDTO;
import com.cg.springbootjobapplication.payload.ReviewDTO;

import java.util.List;


public interface ReviewService {

    

    List<ReviewDTO> getAllReviews();

    ReviewDTO createReviewForCompany(Long companyId,ReviewDTO reviewDTO);

    ReviewDTO getReviewForCompany(Long reviewId,Long companyID);

    ReviewDTO updateReviewForCompany(Long companyId,Long reviewId, ReviewDTO reviewDTO);

    String deleteReviewForCompany(Long reviewId,Long companyId);

    List<ReviewDTO> getReviewsByCompany(Long companyId);
}
