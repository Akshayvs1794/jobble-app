package com.jobble20.controller;

import com.jobble20.dto.JobPostDTO;
import com.jobble20.model.JobPost;
import com.jobble20.service.JobService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/api")
public class JobRestController
{
    private final JobService jobService;

    @GetMapping("/jobPosts")
    public ResponseEntity<?> getAllJobs()
    {
        List<JobPostDTO> jobs = jobService.getAllJobs();
        String msg = "No Job Posts found ..";
        if(jobs.isEmpty()){
            return new ResponseEntity<>(msg,HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(jobs,HttpStatus.FOUND);

    }

    @GetMapping("/jobPost/{postId}")
    public ResponseEntity<?> getJob(@PathVariable int postId)
    {
        JobPostDTO job = jobService.getJobPost(postId);

        return new ResponseEntity<>(job, HttpStatus.FOUND);
    }

    @PostMapping("/jobPost")
    public ResponseEntity<JobPostDTO> addJob(@RequestBody JobPostDTO jobPost)
    {
        return new ResponseEntity<>(jobService.addJob(jobPost),HttpStatus.ACCEPTED);
    }

    @PutMapping("/jobPost/{postId}")
    public ResponseEntity<?> updateJob(@RequestBody JobPost jobPost, @PathVariable int postId)
    {
        return new ResponseEntity<>(jobService.updateJob(jobPost, postId),HttpStatus.ACCEPTED);
    }

    @DeleteMapping("/jobPost/{postId}")
    public ResponseEntity<?> deletePost(@PathVariable int postId)
    {
        jobService.removeJobPost(postId);

        return new ResponseEntity<>(jobService.getAllJobs(),HttpStatus.GONE);
    }

    @GetMapping("/jobPost/keyword/{keyword}")
    public ResponseEntity<List<JobPostDTO>> SearchByKeyword(@PathVariable String keyword)
    {
        return new ResponseEntity<>(jobService.searchKeyword(keyword), HttpStatus.FOUND);
    }
}