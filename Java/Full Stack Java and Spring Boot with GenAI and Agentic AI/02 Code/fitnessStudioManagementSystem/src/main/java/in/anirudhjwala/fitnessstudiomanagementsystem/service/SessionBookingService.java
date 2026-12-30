package in.anirudhjwala.fitnessstudiomanagementsystem.service;

import in.anirudhjwala.fitnessstudiomanagementsystem.entity.Member;
import in.anirudhjwala.fitnessstudiomanagementsystem.entity.SessionBooking;
import in.anirudhjwala.fitnessstudiomanagementsystem.entity.Trainer;
import in.anirudhjwala.fitnessstudiomanagementsystem.repository.MemberRepository;
import in.anirudhjwala.fitnessstudiomanagementsystem.repository.SessionBookingRepository;
import in.anirudhjwala.fitnessstudiomanagementsystem.repository.TrainerRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SessionBookingService {

    private final SessionBookingRepository sessionBookingRepository;
    private final TrainerRepository trainerRepository;
    private final MemberRepository memberRepository;

    @Transactional
    public SessionBooking createNewSessionBooking(
            SessionBooking sessionBooking,
            Long memberId,
            Long trainerId
    ) {
        Member member = memberRepository.findById(memberId).orElseThrow();
        Trainer trainer = trainerRepository.findById(trainerId).orElseThrow();

        sessionBooking.setMember(member);
        sessionBooking.setTrainer(trainer);

        return sessionBookingRepository.save(sessionBooking);
    }


}
