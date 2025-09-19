package est.budget.dto;

import est.budget.domain.Comment;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class CommentResponse {
    private Long commentId;
    private Long articleId;
    private String body;
    private LocalDateTime createdAt;

    private ArticleResponse article;

    public CommentResponse(Comment comment) {
        this.commentId = comment.getId();
        this.articleId = comment.getArticle().getId();
        this.body = comment.getBody();
        this.createdAt = comment.getCreatedAt();
        this.article = new ArticleResponse(comment.getArticle());
    }
}
