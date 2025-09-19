package est.budget.service;

import est.budget.domain.Budget;
import est.budget.dto.AddBudgetRequest;
import est.budget.dto.UpdateBudgetRequest;
import est.budget.repository.BudgetRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BudgetService {

    private final BudgetRepository budgetRepository;

    public BudgetService(BudgetRepository budgetRepository) {

        this.budgetRepository = budgetRepository;
    }

    public Budget save(AddBudgetRequest request) {

        return budgetRepository.save(request.toEntity());
    }

    // 전체 조회
    public List<Budget> findAll() {

        return budgetRepository.findAll();
    }

    // 단건 조회
    public Budget findById(Long id) {

        return budgetRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 ID : " + id));
    }

    // 단건 삭제
    public void deleteById(Long id) {
        budgetRepository.deleteById(id);
    }

    // 전체 삭제
    public void deleteAll() {

        budgetRepository.deleteAll();
    }

    // 수정
    @Transactional
    public Budget update(Long id, UpdateBudgetRequest request) {
        Budget budget = budgetRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 ID : " + id));

        budget.update(request.getTitle(), request.getAmount(), request.getDate());

        return budget;
    }
}