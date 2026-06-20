package com.example.Opportunity_Detector.Controller;

import com.example.Opportunity_Detector.Entity.Comments;
import com.example.Opportunity_Detector.Entity.Opportunity;
import com.example.Opportunity_Detector.Entity.User;
import com.example.Opportunity_Detector.Service.CommentService;
import com.example.Opportunity_Detector.Service.OpportunityService;
import com.example.Opportunity_Detector.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import javax.xml.stream.events.Comment;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/comment")
public class CommentController {

    @Autowired
    private OpportunityService opportunityService;

    @Autowired
    private CommentService commentService;

    @Autowired
    private UserService userService;

    @GetMapping("/{Email}/{id}")
    public ResponseEntity<?> getComment(@PathVariable String Email,@PathVariable Long id){

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User user = userService.findByEmail(email);

        Opportunity opportunity= opportunityService.findById(id).orElse(null);
        boolean check = user.getEmail().equals(Email);
        if(check) {
            List<Comments> saved = opportunity.getCommentInfo();
            return new ResponseEntity<>(saved, HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping("/create/{id}")
    public ResponseEntity<?> createComment(@PathVariable Long id,@RequestBody Comments comment) {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        commentService.saveComment(id,comment);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @Transactional
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateComment(@PathVariable Long id, @RequestBody Comments newComment){

        Comments old = commentService.findById(id);
        old.setContent(newComment != null && !newComment.equals("")? newComment.getContent() : old.getContent());
        old.setCreatedAt(LocalDateTime.now());
        commentService.saveContent(old);
        return new ResponseEntity<>(old,HttpStatus.OK);
    }

    @DeleteMapping("/{id1}/{id2}")
    public ResponseEntity<?> deleteComment(@PathVariable Long id1 ,@PathVariable Long id2){

        Opportunity opportunity = opportunityService.findById(id1).orElse(null);
        boolean delete = opportunity.getCommentInfo().removeIf(x -> x.getId().equals(id2));

        if(!delete) {
            if (commentService.findById(id2) == null && commentService.findById(id2).equals("")) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        }
        commentService.deleteById(id2);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
