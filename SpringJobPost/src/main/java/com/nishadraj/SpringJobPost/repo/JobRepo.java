package com.nishadraj.SpringJobPost.repo;


import com.nishadraj.SpringJobPost.model.JobPost;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepo extends JpaRepository<JobPost, Integer> {
}
