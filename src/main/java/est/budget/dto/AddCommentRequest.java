package est.budget.dto;

import est.budget.domain.Article;
import est.budget.domain.Comment;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Getter
public class AddCommentRequest {
    private String body;

    public Comment toEntity(Article article) {
        return Comment.builder()
                .body(body)
                .article(article)
                .build();
    }
}
