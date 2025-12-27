package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
// import jakarta.persistence.JoinColumn;
// import jakarta.persistence.ManyToOne;


@Entity
public class Feedback {
    @Id
    private Long feedbackId;
    private Integer rating;
    private String comment;
    // @ManyToOne
    // @JoinColumn(name="userId")
    private Long userId;
    // @ManyToOne
    // @JoinColumn(name="productId")
    private Long productId;

    public Feedback()
    {

    }
    public Long getFeedbackId()
    {
        return feedbackId;
    }
    public void setFeedbackId(Long feedbackId)
    {
        this.feedbackId=feedbackId;
    }
    public Integer getRating()
    {
          return rating;
    }
    public void setrating(Integer rating)
    {
        this.rating=rating;
    }
    public String getComment()
    {
        return comment;
    }
    public void setComment(String comment)
    {
        this.comment=comment;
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
