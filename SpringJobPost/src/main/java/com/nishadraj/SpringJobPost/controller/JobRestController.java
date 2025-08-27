package com.nishadraj.SpringJobPost.controller;

import com.nishadraj.SpringJobPost.model.JobPost;
import com.nishadraj.SpringJobPost.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class JobRestController {
    @Autowired
    private JobService service;

    @GetMapping("JobPosts")
    public List <JobPost> getAllJobs(){
        return service.getAllJobs();
    }
    @GetMapping("JobPost/{postId}")
    public Optional<JobPost> getJob(@PathVariable int postId){
        return service.getJob(postId);
    }
    @PostMapping("jobPost")
    public Optional<JobPost> addJob(@RequestBody JobPost jobPost) {
        service.addJob(jobPost);
        return service.getJob(jobPost.getPostId());
    }
    @PutMapping("jobPost")
    public Optional<JobPost> updateJob(@RequestBody JobPost jobPost){
        service.updateJob(jobPost);
        return service.getJob(jobPost.getPostId());
    }

    @DeleteMapping("jobPost/{postId}")
    public String deleteJob(@PathVariable int postId){
        service.deleteJob(postId);
        return "Deleted";
    }
    @GetMapping("load")
    public String loadData(){
        service.load();
        return "success";
    }
}
