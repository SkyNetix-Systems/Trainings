package in.anirudhjwala.chaiauth.services;

import in.anirudhjwala.chaiauth.dtos.JobDto;
import in.anirudhjwala.chaiauth.entities.JobEntity;
import in.anirudhjwala.chaiauth.entities.User;
import in.anirudhjwala.chaiauth.exceptions.ResourceNotFoundException;
import in.anirudhjwala.chaiauth.repositories.JobRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class JobServiceImpl implements JobService {

    private final JobRepository jobRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<JobDto> getAllJobs() {
        return jobRepository
                .findAll()
                .stream()
                .map(jobEntity -> modelMapper.map(jobEntity, JobDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public JobDto createNewJob(JobDto inputJob) {
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        JobEntity jobEntity = modelMapper.map(inputJob, JobEntity.class);

        jobEntity.setAuthor(user);

        return modelMapper.map(jobRepository.save(jobEntity), JobDto.class);
    }

    @Override
    public JobDto getJobById(Long jobId) {
        JobEntity jobEntity = jobRepository
                .findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id "+ jobId));
        return modelMapper.map(jobEntity, JobDto.class);
    }
}
