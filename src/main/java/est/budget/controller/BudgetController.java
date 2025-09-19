package est.budget.controller;

import est.budget.domain.Budget;
import est.budget.dto.AddBudgetRequest;
import est.budget.dto.BudgetResponse;
import est.budget.dto.UpdateBudgetRequest;
import est.budget.service.BudgetService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/budgets")
public class BudgetController {

    private final BudgetService budgetService;

    public BudgetController(BudgetService budgetService) {
        this.budgetService = budgetService;
    }

    // 삽입
    @PostMapping
    public ResponseEntity<Budget> addBudget(@RequestBody AddBudgetRequest request) {
        Budget savedBudget = budgetService.save(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedBudget);
    }

    // 전체 조회
    @GetMapping
    public ResponseEntity<List<BudgetResponse>> findAll() {
        List<BudgetResponse> responseList = budgetService.findAll()
                .stream()
                .map(BudgetResponse::new)
                .toList();

        return ResponseEntity.ok(responseList);
    }

    // 단건 조회
    @GetMapping("/{id}")
    public ResponseEntity<BudgetResponse> findById(@PathVariable Long id) {
        BudgetResponse response = new BudgetResponse(budgetService.findById(id));

        return ResponseEntity.ok(response);
    }

    // 전체 삭제
    @DeleteMapping
    public ResponseEntity<Void> deleteAll() {
        budgetService.deleteAll();

        return ResponseEntity.ok().build();
    }

    // 단건 삭제
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        budgetService.deleteById(id);

        return ResponseEntity.ok().build();
    }

    // 수정
    @PutMapping("/{id}")
    public ResponseEntity<Budget> update(@PathVariable Long id, @RequestBody UpdateBudgetRequest request) {

        return ResponseEntity.status(HttpStatus.OK)
                .body(budgetService.update(id, request));
    }
}