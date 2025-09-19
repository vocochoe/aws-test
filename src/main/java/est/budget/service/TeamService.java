package est.budget.service;

import est.budget.domain.Team;
import est.budget.dto.TeamRequest;
import est.budget.dto.TeamResponse;
import est.budget.repository.TeamRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TeamService {
    private final TeamRepository teamRepository;

    public List<TeamResponse> getTeams() {

        return teamRepository.findAll()
                .stream()
                .map(t -> new TeamResponse(t.getId(), t.getName()))
                .toList();
    }

    public TeamResponse addTeam(TeamRequest request) {
        Team team = new Team();
        team.updateName(request.getName());
        Team saved = teamRepository.save(team);

        return new TeamResponse(saved.getId(), saved.getName());
    }

    public TeamResponse updateTeam(Long id, TeamRequest request) {
        Team team = teamRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("해당하는 id의 Team이 존재하지 않습니다. id=" + id));
        team.updateName(request.getName());

        return new TeamResponse(team.getId(), team.getName());
    }

    public Team getTeamEntity(Long id) {

        return teamRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("해당하는 id의 Team이 존재하지 않습니다. id=" + id));
    }
}