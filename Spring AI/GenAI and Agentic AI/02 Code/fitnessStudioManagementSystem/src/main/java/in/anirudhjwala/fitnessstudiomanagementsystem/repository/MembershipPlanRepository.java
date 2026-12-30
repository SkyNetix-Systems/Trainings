package in.anirudhjwala.fitnessstudiomanagementsystem.repository;

import in.anirudhjwala.fitnessstudiomanagementsystem.entity.MembershipPlan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MembershipPlanRepository extends JpaRepository<MembershipPlan, Long> {
}
