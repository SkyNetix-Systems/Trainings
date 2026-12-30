package in.anirudhjwala.chaiauth.controllers;

import in.anirudhjwala.chaiauth.dtos.JobDto;
import in.anirudhjwala.chaiauth.services.JobService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/jobs")
@RequiredArgsConstructor
public class JobController {

    private final JobService jobService;

    @GetMapping
    @Secured({"ROLE_USER", "ROLE_HR"})
    public List<JobDto> getAllJobs() {
        return jobService.getAllJobs();
    }

    // @PreAuthorize("hasAnyRole('USER', 'HR') OR hasAuthority('JOB_VIEW')")
    @GetMapping("/{jobId}")
    @PreAuthorize("@jobSecurity.isOwnerOfJob(#jobId)")
    public JobDto getJobById(@PathVariable Long jobId) {
        return jobService.getJobById(jobId);
    }

    @PostMapping
    public JobDto createNewJob(@RequestBody JobDto inputJob) {
        return jobService.createNewJob(inputJob);
    }
}
