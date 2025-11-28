package com.jobble20.mapper;

import com.jobble20.dto.JobPostDTO;
import com.jobble20.model.JobPost;

public class JobPostMapper
{
    public static JobPost mapToJobPost(JobPostDTO jPDTO)
    {
        JobPost jobPost = new JobPost();

        jobPost.setPostId(jPDTO.getPostId());
        jobPost.setPostProfile(jPDTO.getPostProfile());
        jobPost.setPostDesc(jPDTO.getPostDesc());
        jobPost.setReqExperience(jPDTO.getReqExperience());
        jobPost.setPostTechStack(jPDTO.getPostTechStack());

        return jobPost;
    }

    public static JobPostDTO mapToJobPostDTO(JobPost jp)
    {
        return new JobPostDTO(jp.getPostId(),
                                jp.getPostProfile(),
                                jp.getPostDesc(),
                                jp.getReqExperience(),
                                jp.getPostTechStack());
    }

//    public static JobPost mapToJobPostInt(int id)
//    {
//        JobPost jp = new JobPost();
//        if(id == jp.getPostId())
//        {
//            jp = new JobPost(jp.getPostId(),
//                    jp.getPostProfile(),
//                    jp.getPostDesc(),
//                    jp.getReqExperience(),
//                    jp.getPostTechStack());
//        }
//
//        return jp;
//    }
}