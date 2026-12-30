package in.anirudhjwala.fitnessstudiomanagementsystem;

import in.anirudhjwala.fitnessstudiomanagementsystem.entity.MembershipPlan;
import in.anirudhjwala.fitnessstudiomanagementsystem.service.MemberService;
import in.anirudhjwala.fitnessstudiomanagementsystem.service.MembershipPlanService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

@SpringBootTest
public class MembershipPlanTests {

    @Autowired
    private MemberService memberService;

    @Autowired
    private MembershipPlanService membershipPlanService;

    @Test
    void testAssignMembershipPlanToMember() {
        MembershipPlan membershipPlan = MembershipPlan
                .builder()
                .provider("FitLife Club")
                .planNumber("FLC_23G")
                .validUntil(LocalDate.of(2030, 1, 1))
                .build();

        MembershipPlan updateMembershipPlan = memberService.assignMembershipPlanToMember(
                membershipPlan,
                1L
        );

        System.out.println(updateMembershipPlan);

        memberService.deleteMember(1L);
    }

    @Test
    void testRemoveMembershipPlanFromAMember() {
        MembershipPlan membershipPlan = MembershipPlan
                .builder()
                .provider("FitLife Club")
                .planNumber("FLC_23G")
                .validUntil(LocalDate.of(2030, 1, 1))
                .build();

        memberService.assignMembershipPlanToMember(
                membershipPlan,
                1L
        );

        membershipPlanService.removeMembershipPlanOfAMember(1L);
    }

}
