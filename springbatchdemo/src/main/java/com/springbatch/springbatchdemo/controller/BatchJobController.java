package com.springbatch.springbatchdemo.controller;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BatchJobController {

    private final JobLauncher jobLauncher;
    private final Job job;

    public BatchJobController(
            JobLauncher jobLauncher,
            @Qualifier("job1") Job job) {

        this.jobLauncher = jobLauncher;
        this.job = job;
    }

    @GetMapping("/launchJob/{id}")
    public String handle(@PathVariable String id) throws Exception {

        jobLauncher.run(
                job,
                new JobParametersBuilder()
                .addString("param", id)
                .addLong("time", System.currentTimeMillis())
                .toJobParameters()
        );

        return "Job launched successfully";
    }
}
