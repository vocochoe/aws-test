package est.budget.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class ExternalArticleDto {
    private Long id;
    private String title;
    private String body;
}