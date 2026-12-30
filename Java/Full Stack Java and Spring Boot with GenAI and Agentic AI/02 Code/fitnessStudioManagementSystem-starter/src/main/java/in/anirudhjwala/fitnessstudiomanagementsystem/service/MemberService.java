package in.anirudhjwala.fitnessstudiomanagementsystem.service;

import in.anirudhjwala.fitnessstudiomanagementsystem.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepository memberRepository;

}
