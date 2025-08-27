package com.nishadraj.SpringJobPost.service;

import com.nishadraj.SpringJobPost.model.JobPost;
import com.nishadraj.SpringJobPost.repo.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class JobService {
    @Autowired
    private JobRepo repo;
    public List<JobPost> getAllJobs() {
        return repo.findAll();
    }

    public Optional<JobPost> getJob(int postId) {
        return repo.findById(postId);
    }

    public void addJob(JobPost jobPost) {
        repo.save(jobPost);
    }

    public void updateJob(JobPost jobPost) {
        repo.save(jobPost);
    }

    public void deleteJob(int postId) {
        repo.deleteById(postId);
    }

    public void load() {
        List<JobPost> jobs= new ArrayList<>(List.of(new JobPost(1,"Software Engineer","Exciting opportunity for software enineer.",3,List.of("java","Spring","SQL")),new JobPost(2,"Qality Engineer","Exciting oppertunity for engineer",2, List.of("java","maven","Selenium"))));
        repo.saveAll(jobs);
    }
}
