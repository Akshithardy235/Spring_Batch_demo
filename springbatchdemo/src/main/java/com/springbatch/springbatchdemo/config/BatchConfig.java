package com.springbatch.springbatchdemo.config;

import com.springbatch.springbatchdemo.decider.MyJobExecutionDecider;
import com.springbatch.springbatchdemo.listener.MyStepExecutionListener;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.StepExecutionListener;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.job.flow.JobExecutionDecider;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
public class BatchConfig {

    @Bean
    public Job job1(JobRepository jobRepository,
                    Step step1,
                    Step step2,
                    Step step3,
                    Step step4) {
        return new JobBuilder("job1", jobRepository)
                .start(step1)
                    .on("COMPLETED").to(decider())
                        .on("TEST_STATUS").to(step2)
                    .from(decider())
                        .on("*").to(step3)
                .end()
                .build();

        /*return new JobBuilder("job1", jobRepository)
                .start(step1)
                .next(step2)
                .next(step3)
                .build();
         */

        /* here it will check the exit status of step
        return new JobBuilder("job1", jobRepository)
                .start(step1)
                .on("COMPLETED").to(step2)
                .from(step2).on("COMPLETED").to(step3)
                .end()
                .build();
        */

        // here in place of FAILED status we can replace it as * to catch all type of status

        /*return new JobBuilder("job1", jobRepository)
                .start(step1)
                    .on("COMPLETED").to(step2)
                //from(step2).on("COMPLETED").to(step3) or
                .from(step2)
                    .on("TEST_STATUS").to(step3)
                .from(step2)
                    .on("*").to(step4)
                .end()
                .build();
         */
    }

    @Bean
    public StepExecutionListener myStepExecutionListener() {

        return new MyStepExecutionListener();
    }

    @Bean
    public JobExecutionDecider decider() {

        return new MyJobExecutionDecider();
    }

    @Bean
    public Step step1(JobRepository jobRepository,
                      PlatformTransactionManager transactionManager) {

        return new StepBuilder("step1", jobRepository)
                .tasklet((contribution, chunkContext) -> {
                    System.out.println("Step1 is executed!.......");
                    return RepeatStatus.FINISHED;
                }, transactionManager)
                .build();
    }

    @Bean
    public Step step2(JobRepository jobRepository,
                      PlatformTransactionManager transactionManager) {

        return new StepBuilder("step2", jobRepository)
                .tasklet((contribution, chunkContext) -> {

                    boolean isCheck = false;
                    if(isCheck) {
                        throw new Exception("Test Exception");
                    }

                    System.out.println("Step2 is executed!.......");
                    return RepeatStatus.FINISHED;
                }, transactionManager)
                .build();
    }

    @Bean
    public Step step3(JobRepository jobRepository,
                      PlatformTransactionManager transactionManager) {

        return new StepBuilder("step3", jobRepository)
                .tasklet((contribution, chunkContext) -> {
                    System.out.println("Step3 is executed!.......");
                    return RepeatStatus.FINISHED;
                }, transactionManager)
                .build();
    }

    @Bean
    public Step step4(JobRepository jobRepository,
                      PlatformTransactionManager transactionManager) {

        return new StepBuilder("step4", jobRepository)
                .tasklet((contribution, chunkContext) -> {
                    System.out.println("Step4 is executed!.......");
                    return RepeatStatus.FINISHED;
                }, transactionManager)
                .build();
    }


}
