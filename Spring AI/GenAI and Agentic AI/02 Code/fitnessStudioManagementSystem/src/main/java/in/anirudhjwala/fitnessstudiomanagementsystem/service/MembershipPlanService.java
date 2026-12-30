package in.anirudhjwala.fitnessstudiomanagementsystem.service;

import in.anirudhjwala.fitnessstudiomanagementsystem.entity.Member;
import in.anirudhjwala.fitnessstudiomanagementsystem.repository.MemberRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MembershipPlanService {

    private final MemberRepository memberRepository;

    @Transactional
    public Member removeMembershipPlanOfAMember(
            Long memberId
    ) {
        Member member = memberRepository.findById(memberId).orElseThrow();

        member.setMembershipPlan(null);

        return member;
    }

}
