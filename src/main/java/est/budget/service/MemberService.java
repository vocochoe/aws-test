package est.budget.service;

import est.budget.domain.Member;
import est.budget.domain.Team;
import est.budget.dto.MemberRequest;
import est.budget.dto.MemberResponse;
import est.budget.dto.TeamResponse;
import est.budget.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MemberService {
    private final MemberRepository memberRepository;
    private final TeamService teamService;

    public List<MemberResponse> getMembers() {

        return memberRepository.findAll()
                .stream()
                .map(m -> new MemberResponse(
                        m.getId(),
                        m.getName(),
                        new TeamResponse(m.getTeam().getId(), m.getTeam().getName())
                ))
                .toList();
    }

    public MemberResponse addMember(Long teamId, MemberRequest request) {
        Team team = teamService.getTeamEntity(teamId);
        Member member = new Member();
        member.setName(request.getName());
        member.setTeam(team);
        Member saved = memberRepository.save(member);

        return new MemberResponse(saved.getId(),
                saved.getName(),
                new TeamResponse(team.getId(), team.getName()));
    }
}