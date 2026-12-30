package in.anirudhjwala.chailms.repositories;

import in.anirudhjwala.chailms.entities.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<StudentEntity, Long> {
}
