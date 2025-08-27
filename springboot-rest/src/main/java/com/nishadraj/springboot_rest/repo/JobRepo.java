package com.nishadraj.springboot_rest.repo;

import com.nishadraj.springboot_rest.model.JobPost;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class JobRepo {
    List<JobPost> jobs=new ArrayList<>();
    public JobRepo()
    {
        jobs.add(new JobPost(1,"Java Developer","Must have good experience in java",2,List.of("Core java","J2EE","SpringBoot","Hibernate")));
        jobs.add(new JobPost(2,"React Developer","Must have good experience in React",2,List.of("Javascript","React","HTML","CSS")));
    }
    public List<JobPost> getAlljobs() {
        return jobs;
    }
    public void addJobPost(JobPost job){
        jobs.add(job);
    }

    public JobPost getJob(int postId) {
        for(JobPost job:jobs){
            if(job.getPostId()==postId)
            {return job;}
        }
        return null;
    }
}
