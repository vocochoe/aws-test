package est.budget.dto;

import java.time.LocalDate;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class UpdateBudgetRequest {
    private String title;
    private int amount;
    private LocalDate date;

    public UpdateBudgetRequest(String title, int amount, LocalDate date) {
        this.title = title;
        this.amount = amount;
        this.date = date;
    }
}