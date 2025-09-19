package est.budget.controller;

import est.budget.dto.TeamRequest;
import est.budget.dto.TeamResponse;
import est.budget.service.TeamService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/teams")
public class TeamController {
    private final TeamService teamService;

    @GetMapping
    public List<TeamResponse> getTeams() {

        return teamService.getTeams();
    }

    @PostMapping
    public TeamResponse addTeam(@RequestBody TeamRequest request) {

        return teamService.addTeam(request);
    }

    @PutMapping("/{id}")
    public TeamResponse updateTeam(@PathVariable Long id, @RequestBody TeamRequest request) {

        return teamService.updateTeam(id, request);
    }
}