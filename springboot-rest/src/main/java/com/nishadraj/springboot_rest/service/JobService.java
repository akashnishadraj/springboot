package com.nishadraj.springboot_rest.service;

import com.nishadraj.springboot_rest.model.JobPost;
import com.nishadraj.springboot_rest.repo.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {
    @Autowired
    private JobRepo repo;
    public List<JobPost> getAllJobs() {
        return repo.getAlljobs();
    }
    public JobPost getJob(int postId) {
        return repo.getJob(postId);
    }
    public void addJob(JobPost job)
    {
        repo.addJobPost(job);
    }
}
