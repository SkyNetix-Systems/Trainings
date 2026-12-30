package in.anirudhjwala.chaiauth.repositories;

import in.anirudhjwala.chaiauth.entities.JobEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JobRepository extends JpaRepository<JobEntity, Long> {
}
