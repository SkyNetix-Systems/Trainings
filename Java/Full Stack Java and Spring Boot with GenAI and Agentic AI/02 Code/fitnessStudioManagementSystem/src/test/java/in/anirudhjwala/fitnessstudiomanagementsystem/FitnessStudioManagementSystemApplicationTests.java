package in.anirudhjwala.fitnessstudiomanagementsystem;

import in.anirudhjwala.fitnessstudiomanagementsystem.dto.CMemberInfo;
import in.anirudhjwala.fitnessstudiomanagementsystem.dto.IMemberInfo;
import in.anirudhjwala.fitnessstudiomanagementsystem.dto.MembershipTierStats;
import in.anirudhjwala.fitnessstudiomanagementsystem.entity.Member;
import in.anirudhjwala.fitnessstudiomanagementsystem.repository.MemberRepository;
import in.anirudhjwala.fitnessstudiomanagementsystem.service.MemberService;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class FitnessStudioManagementSystemApplicationTests {
	@Autowired
	private MemberRepository memberRepository;

	@Autowired
	private MemberService memberService;

	@Test
	@Transactional
	void testMember() {
		List<Member> memberList = memberRepository.findAll();

		for (var member : memberList) {
			System.out.println(member.getBookings());
		}
	}

	@Test
	void testMemberOptimised() {
		List<Member> memberList = memberRepository.getAllMemberWithSessionBookings();

		for (var member : memberList) {
			System.out.println(member);
		}
	}

	@Test
	void testMemberProjectionInterface() {
		List<IMemberInfo> memberList = memberRepository.getAllMembers();

		for (var member : memberList) {
			System.out.print(member.getId() + " ");
			System.out.print(member.getName() + " ");
			System.out.println(member.getEmail());
		}
	}

	@Test
	void testMemberProjectionConcrete() {
		List<CMemberInfo> memberList = memberRepository.getAllMembersConcrete();

		for (var member : memberList) {
			System.out.print(member.getId() + " ");
			System.out.println(member.getName());
		}
	}

	@Test
	void testMemberAggregation() {
		List<MembershipTierStats> memberList = memberRepository.getMembershipTierStats();

		for (var member : memberList) {
			System.out.print(member.getMembershipTier() + " ");
			System.out.println(member.getCount());
		}
	}

	@Test
	void testMemberUpdate() {
		int noOfEffectedRows = memberRepository.updateMemberById("Ranbhir Kapoor", 1L);

		System.out.println(noOfEffectedRows);
	}

	@Test
	void testMemberService() {
		memberService.testMemberRepositoryTransactional();
	}

}
