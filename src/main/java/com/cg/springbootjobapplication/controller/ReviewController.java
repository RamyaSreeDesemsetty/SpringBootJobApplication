package com.cg.springbootjobapplication.controller;

import com.cg.springbootjobapplication.payload.CompanyDTO;
import com.cg.springbootjobapplication.payload.ReviewDTO;
import com.cg.springbootjobapplication.service.CompanyService;
import com.cg.springbootjobapplication.service.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/review")
public class ReviewController {

    @Autowired
    private ReviewService reviewService;

    @GetMapping("/allReviews")
    public ResponseEntity<List<ReviewDTO>> getAllReviews(){
        return new ResponseEntity<>(reviewService.getAllReviews(), HttpStatus.OK);
    }
    @GetMapping("/allReviews/{companyId}")
    public ResponseEntity<List<ReviewDTO>> getReviewsByCompany(@PathVariable Long companyId){
        return new ResponseEntity<>(reviewService.getReviewsByCompany(companyId), HttpStatus.OK);
    }
    @PostMapping("/create/{companyId}")
    public ResponseEntity<ReviewDTO> createReviewForCompany(@PathVariable Long companyId,@RequestBody ReviewDTO reviewDTO){
        return new ResponseEntity<>(reviewService.createReviewForCompany(companyId,reviewDTO),HttpStatus.CREATED);
    }

    @GetMapping("/getReview/{reviewId}/company/{companyId}")
    public ResponseEntity<ReviewDTO> getReviewForCompany(@PathVariable Long reviewId, @PathVariable Long companyId){
        return new ResponseEntity<>(reviewService.getReviewForCompany(reviewId,companyId),HttpStatus.OK);
    }

    @PutMapping("/update/{reviewId}/company/{companyId}")
    public ResponseEntity<ReviewDTO> updateReview(@PathVariable Long companyId,@PathVariable Long reviewId,@RequestBody ReviewDTO reviewDTO){
        return new ResponseEntity<>(reviewService.updateReviewForCompany(companyId,reviewId,reviewDTO),HttpStatus.CREATED);
    }

    @DeleteMapping("/delete/{reviewId}/company/{companyId}")
    public ResponseEntity<String> deleteReview(@PathVariable Long reviewId,@PathVariable Long companyId){
        return new ResponseEntity<>(reviewService.deleteReviewForCompany(reviewId,companyId),HttpStatus.OK);
    }

}
