package com.jobble20;

import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class JobbleApplication
{
	public static void main(String[] args)
    {
		SpringApplication.run(JobbleApplication.class, args);

        System.err.println("Jobble 2.0 is running ..");
	}
}