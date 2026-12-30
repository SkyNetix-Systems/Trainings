package in.anirudhjwala.chaiauth.utils;

import in.anirudhjwala.chaiauth.dtos.JobDto;
import in.anirudhjwala.chaiauth.entities.User;
import in.anirudhjwala.chaiauth.services.JobService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class JobSecurity {
    private final JobService jobService;

    public boolean isOwnerOfJob(Long jobId) {
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        JobDto jobDto = jobService.getJobById(jobId);

        return jobDto.getAuthor().getId().equals(user.getId());
    }

}
