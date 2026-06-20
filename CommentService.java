package com.example.Opportunity_Detector.Service;

import com.example.Opportunity_Detector.Entity.Comments;
import com.example.Opportunity_Detector.Entity.Opportunity;
import com.example.Opportunity_Detector.Repository.CommentRepository;
import com.example.Opportunity_Detector.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Component
public class CommentService {
    @Autowired
    private CommentRepository commentRepository;

    @Autowired
    private OpportunityService opportunityService;

    public void saveComment(Long id,Comments comment){

        Opportunity application = opportunityService.findById(id).orElse(null);
        comment.setCreatedAt(LocalDateTime.now());

        if(application == null){
           throw new RuntimeException("Opportunity doesn't exist with this id:"+id);
        }
        Comments saved = commentRepository.save(comment);
        application.getCommentInfo().add(saved);
        opportunityService.saveInfo(application);
    }

    @Transactional
    public void saveContent(Comments comment){
         commentRepository.save(comment);
    }

    public Comments findById(Long id){
        return commentRepository.findById(id).orElse(null);
    }

    @Transactional
    public void deleteById(Long id){
        commentRepository.deleteById(id);
    }
}
