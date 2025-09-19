package est.budget.domain;

import jakarta.persistence.*;
import java.time.LocalDate;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Getter
@NoArgsConstructor
@ToString
public class Budget {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private int amount;

    @Column(nullable = false)
    private LocalDate date;

    @Builder
    public Budget(String title, int amount, LocalDate date) {
        this.title = title;
        this.amount = amount;
        this.date = date;
    }

    public void update(String title, int amount, LocalDate date) {
        this.title = title;
        this.amount = amount;
        this.date = date;
    }
}
