package com.mongo.MongoDBConnection.Controller;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BatchController {

    @Autowired
    private JobLauncher jobLauncher;

    @Autowired
    private Job productJob;

    @PostMapping("/start-batch")
    public String startBatch() throws Exception {
        // Add a unique parameter each time (using timestamp)
        JobParameters jobParameters = new JobParametersBuilder()
                .addLong("startTime", System.currentTimeMillis())
                .toJobParameters();

        JobExecution execution = jobLauncher.run(productJob, jobParameters);
        return "Batch job started with status: " + execution.getStatus();
    }
}
