package in.anirudhjwala.fitnessstudiomanagementsystem.repository;

import in.anirudhjwala.fitnessstudiomanagementsystem.entity.Trainer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TrainerRepository extends JpaRepository<Trainer, Long> {
}
