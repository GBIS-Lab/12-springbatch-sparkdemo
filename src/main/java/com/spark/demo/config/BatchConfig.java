package com.spark.demo.config;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

import com.spark.demo.task.SparkTasklet;

@Configuration
@EnableBatchProcessing
public class BatchConfig {

    @Bean
    public Job sparkJob(JobRepository jobRepository, Step sparkStep) {
        return new JobBuilder("sparkJob", jobRepository)
                .start(sparkStep)
                .build();
    }

    @Bean
    public Step sparkStep(JobRepository jobRepository,
                          PlatformTransactionManager transactionManager) {
        return new StepBuilder("sparkStep", jobRepository)
                .tasklet(new SparkTasklet(), transactionManager)
                .build();
    }
}

