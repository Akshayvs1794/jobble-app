package com.jobble20.service;

import com.jobble20.dto.JobPostDTO;
import com.jobble20.exception.EmptyInputException;
import com.jobble20.mapper.JobPostMapper;
import com.jobble20.model.JobPost;
import com.jobble20.repository.JobRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.naming.directory.NoSuchAttributeException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class JobserviceImpl implements JobService
{
    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public JobPostDTO addJob(JobPostDTO jpDto)
    {
        JobPost post = modelMapper.map(jpDto, JobPost.class);

        if( jpDto.getPostId() <= 0 || jpDto.getPostProfile().isEmpty() ){
            throw  new EmptyInputException("601", "Input field are empty ..");
        }

        JobPost jobPost = jobRepository.save(post);

        return modelMapper.map(jobPost, JobPostDTO.class);
    }

    @Override
    public List<JobPostDTO> getAllJobs()
    {
        List<JobPostDTO> jobPostDTOS = jobRepository.findAll()
                .stream()
                .map((post) -> modelMapper.map(post, JobPostDTO.class))
                .toList();

        return jobPostDTOS;
    }

    @Override
    public JobPostDTO getJobPost(int postId)
    {
        JobPost post = null;

        String msg = "No value is present in DB, Please change your request ..";

        post = jobRepository.findById(postId).get();//orElseThrow(() -> new RuntimeException(msg));
//        try {
//            post = jobRepository.findById(postId).orElseThrow(() -> new NoSuchFieldException(msg));
//        } catch (NoSuchFieldException e) {
//            System.err.println("Error : "+e.getMessage());
//        }

        return modelMapper.map(post, JobPostDTO.class);
    }

    @Override
    public JobPostDTO updateJob(JobPost jobPost, int postId)
    {
        JobPost job = null;
        Optional<JobPost> pId = jobRepository.findById(postId);

        if(pId.isPresent()){
            job = jobRepository.save(jobPost);
        }else {
            job = jobPost;
        }

        return modelMapper.map(job, JobPostDTO.class);
    }

    @Override
    public JobPostDTO removeJobPost(int postId)
    {
        JobPost post = jobRepository.findById(postId).get();
        if(postId == post.getPostId()){
            jobRepository.deleteById(postId);
        }

        return modelMapper.map(post, JobPostDTO.class);
    }

    public List<JobPostDTO> searchKeyword(String keyword)
    {
        List<JobPostDTO> result = jobRepository.findByPostProfileContainingOrPostDescContaining(keyword, keyword)
                .stream()
                .map((post) -> modelMapper.map(post, JobPostDTO.class))
                .toList();

        return result;
    }

}
