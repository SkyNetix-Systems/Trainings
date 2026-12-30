package in.anirudhjwala.fitnessstudiomanagementsystem.repository;

import in.anirudhjwala.fitnessstudiomanagementsystem.dto.CMemberInfo;
import in.anirudhjwala.fitnessstudiomanagementsystem.dto.IMemberInfo;
import in.anirudhjwala.fitnessstudiomanagementsystem.dto.MembershipTierStats;
import in.anirudhjwala.fitnessstudiomanagementsystem.entity.Member;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface MemberRepository extends JpaRepository<Member, Long> {

    @Query("""
        SELECT
            m.id as id,
            m.name as name,
            m.email as email
        FROM Member m
    """)
    List<IMemberInfo> getAllMembers();

    @Query("""
           SELECT
               new in.anirudhjwala.fitnessstudiomanagementsystem.dto.CMemberInfo(
                   m.id,
                   m.name
               )
           FROM Member m
    """)
    List<CMemberInfo> getAllMembersConcrete();

    @Query("""
        SELECT new in.anirudhjwala.fitnessstudiomanagementsystem.dto.MembershipTierStats(
            m.membershipTier,
            COUNT(m)
        )
        FROM Member m
        WHERE m.membershipTier IS NOT NULL
        GROUP BY m.membershipTier
        ORDER BY COUNT(m) DESC
    """)
    List<MembershipTierStats> getMembershipTierStats();

    @Modifying
    @Transactional
    @Query("""
        UPDATE Member m
        SET m.name = :name
        WHERE m.id = :id
    """)
    int updateMemberById(@Param("name") String name, @Param("id") Long id);

    @Query("""
        SELECT DISTINCT m
        FROM Member m
        LEFT JOIN FETCH m.bookings
    """)
    List<Member> getAllMemberWithSessionBookings();

}
