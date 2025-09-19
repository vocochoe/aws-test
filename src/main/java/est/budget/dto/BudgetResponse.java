package est.budget.dto;

import est.budget.domain.Budget;
import lombok.Getter;

import java.time.LocalDate;

@Getter
public class BudgetResponse {
    private Long id;
    private String title;
    private int amount;
    private LocalDate date;

    public BudgetResponse(Budget budget) {
        this.id = budget.getId();
        this.title = budget.getTitle();
        this.amount = budget.getAmount();
        this.date = budget.getDate();
    }
}