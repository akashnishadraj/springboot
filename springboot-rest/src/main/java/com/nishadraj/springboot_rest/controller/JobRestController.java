package com.nishadraj.springboot_rest.controller;

import com.nishadraj.springboot_rest.model.JobPost;
import com.nishadraj.springboot_rest.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class JobRestController {
    @Autowired
    private JobService service;
    @RequestMapping("/jobPosts")
    public List <JobPost> getAllJobs(){
       return service.getAllJobs();
    }
    @RequestMapping("/jobPost/{postId}")
    public JobPost getJob(@PathVariable int postId){
        return service.getJob(postId);
    }

}
