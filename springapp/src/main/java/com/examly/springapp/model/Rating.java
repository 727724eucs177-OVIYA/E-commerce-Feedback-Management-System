package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
// import jakarta.persistence.JoinColumn;
// import jakarta.persistence.ManyToOne;

@Entity
public class Rating {
   
    @Id
    private Long ratingId;
    private Integer score;
    // @ManyToOne
    // @JoinColumn(name="userId")
    private Long userId;
    // @ManyToOne
    // @JoinColumn(name="productId")
    private Long productId;

    public Rating()
    {

    }

    public Long getRatingId()
    {
        return ratingId;
    }
    public void setRatingId(Long ratingId)
    {
        this.ratingId=ratingId;
    }
    public Integer getScore()
    {
        return score;
    }
    public void setScore(Integer score)
    {
        this.score=score;
    }
    public Long getUserId()
    {
        return userId;
    }
    public void setUserId(Long userId)
    {
        this.userId=userId;
    }
    public Long getProductId()
    {
        return productId;
    }
    public void setProductId(Long productId)
    {
        this.productId=productId;
    }
}
