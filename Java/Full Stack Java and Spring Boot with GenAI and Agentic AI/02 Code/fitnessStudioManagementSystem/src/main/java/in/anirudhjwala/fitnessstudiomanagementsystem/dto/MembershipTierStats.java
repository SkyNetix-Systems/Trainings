package in.anirudhjwala.fitnessstudiomanagementsystem.dto;

import in.anirudhjwala.fitnessstudiomanagementsystem.entity.type.MembershipTier;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
@AllArgsConstructor
public class MembershipTierStats {

    private final MembershipTier membershipTier;

    private final Long count;

}
