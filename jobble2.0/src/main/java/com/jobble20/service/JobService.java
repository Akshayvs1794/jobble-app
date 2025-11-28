package com.jobble20.service;

import com.jobble20.dto.JobPostDTO;
import com.jobble20.model.JobPost;
import com.jobble20.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;

import javax.naming.directory.NoSuchAttributeException;
import java.util.List;

@Service
public interface JobService
{
    public JobPostDTO addJob(JobPostDTO jobPostDto);

    public List<JobPostDTO> getAllJobs();

    public JobPostDTO getJobPost(int postId);

    public JobPostDTO updateJob(JobPost jobPost, int postId);

    public JobPostDTO removeJobPost(int postId);

    public List<JobPostDTO> searchKeyword(String keyword);
}