package est.budget.controller;

import est.budget.dto.MemberRequest;
import est.budget.dto.MemberResponse;
import est.budget.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping
public class MemberController {
    private final MemberService memberService;

    @GetMapping("/members")
    public List<MemberResponse> getMembers() {

        return memberService.getMembers();
    }

    @PostMapping("/teams/{teamId}/members")
    public MemberResponse addMember(@PathVariable Long teamId, @RequestBody MemberRequest request) {

        return memberService.addMember(teamId, request);
    }
}