package com.cg.springbootjobapplication.service;

import com.cg.springbootjobapplication.exception.APIException;
import com.cg.springbootjobapplication.exception.ResourceNotFoundException;
import com.cg.springbootjobapplication.model.Company;
import com.cg.springbootjobapplication.model.Review;
import com.cg.springbootjobapplication.payload.CompanyDTO;
import com.cg.springbootjobapplication.payload.ReviewDTO;
import com.cg.springbootjobapplication.repository.ReviewRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewServiceImpl implements ReviewService{
    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private CompanyService companyService;

    @Override
    public List<ReviewDTO> getAllReviews() {
        List<Review> reviews = reviewRepository.findAll();
        List<ReviewDTO> reviewDTOS = reviews.stream().map(review->modelMapper.map(review,ReviewDTO.class)).toList();

        return reviewDTOS;
    }

    @Override
    public ReviewDTO createReviewForCompany(Long companyId,ReviewDTO reviewDTO) {
        CompanyDTO companyDTO = companyService.getCompany(companyId);


        Company company = modelMapper.map(companyDTO, Company.class);
        Review review = modelMapper.map(reviewDTO, Review.class);
        if (company != null) {
            review.setCompany(company);
        }
        else{
            throw new APIException("The company with id "+ companyId + "was not found");
        }
        Review saveReview = reviewRepository.save(review);
        return modelMapper.map(saveReview, ReviewDTO.class);

    }

    @Override
    public ReviewDTO getReviewForCompany(Long reviewId,Long companyId) {
        List<Review> reviews = reviewRepository.findByCompany_CompanyId(companyId);
        if(reviews==null){
            throw new ResourceNotFoundException("The company with id "+ companyId + "was not found");
        }

        Review review = reviews.stream().filter(r->r.getReviewId().equals(reviewId))
                .findFirst()
                .orElseThrow(()-> new ResourceNotFoundException("The review with id "+reviewId +" was not found"));

        return modelMapper.map(review,ReviewDTO.class);
    }

//    @Override
//    public ReviewDTO updateReviewForCompany(Long companyId,Long reviewId, ReviewDTO reviewDTO) {
//        Review existsReviewFromDB = reviewRepository.findById(reviewId)
//                .orElseThrow(() -> new ResourceNotFoundException("The review with id " + reviewId + " was not found"));
//        Review review = modelMapper.map(reviewDTO, Review.class);
//        if (review.getCompany().getCompanyId().equals(companyId)) {
//
//            existsReviewFromDB.setReviewTitle(review.getReviewTitle());
//            existsReviewFromDB.setReviewDescription(review.getReviewDescription());
//            existsReviewFromDB.setRating(review.getRating());
//            reviewRepository.save(existsReviewFromDB);
//            return modelMapper.map(existsReviewFromDB, ReviewDTO.class);
//        } else {
//            throw new APIException("The review does not belongs to company");
//        }
//    }
@Override
public ReviewDTO updateReviewForCompany(Long companyId, Long reviewId, ReviewDTO reviewDTO) {
    // Fetch the existing review
    Review existingReview = reviewRepository.findById(reviewId)
            .orElseThrow(() -> new ResourceNotFoundException("The review with id " + reviewId + " was not found"));

    // Validate that the review belongs to the specified company
    if (!existingReview.getCompany().getCompanyId().equals(companyId)) {
        throw new APIException("The review does not belong to the specified company");
    }

    // Update fields
    existingReview.setReviewTitle(reviewDTO.getReviewTitle());
    existingReview.setReviewDescription(reviewDTO.getReviewDescription());
    existingReview.setRating(reviewDTO.getRating());

    // Save and return
    Review updatedReview = reviewRepository.save(existingReview);
    return modelMapper.map(updatedReview, ReviewDTO.class);
}

    @Override
    public String deleteReviewForCompany(Long reviewId,Long companyId) {
        Review existsReviewFromDB = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new ResourceNotFoundException("The review with id " + reviewId + " was not found"));

        if (existsReviewFromDB.getCompany().getCompanyId().equals(companyId)) {
            reviewRepository.delete(existsReviewFromDB);
            return "Review deleted successfully";
        } else {
            throw new APIException("The review does not belongs to company");
        }
    }

    @Override
    public List<ReviewDTO> getReviewsByCompany(Long companyId) {
        List<Review> reviews= reviewRepository.findByCompany_CompanyId(companyId);

        List<ReviewDTO> reviewDTOS = reviews.stream().map(review->modelMapper.map(review,ReviewDTO.class)).toList();

        return reviewDTOS;
    }
}
