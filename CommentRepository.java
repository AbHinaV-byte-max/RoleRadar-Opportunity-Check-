package com.example.Opportunity_Detector.Repository;

import com.example.Opportunity_Detector.Entity.Comments;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentRepository extends JpaRepository<Comments,Long> {
}
