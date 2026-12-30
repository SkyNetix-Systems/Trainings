package in.anirudhjwala.fitnessstudiomanagementsystem.repository;

import in.anirudhjwala.fitnessstudiomanagementsystem.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepository extends JpaRepository<Member, Long> {
}
