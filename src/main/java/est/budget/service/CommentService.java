package est.budget.service;

import est.budget.domain.Article;
import est.budget.domain.Comment;
import est.budget.dto.AddCommentRequest;
import est.budget.dto.UpdateCommentRequest;
import est.budget.repository.BlogRepository;
import est.budget.repository.CommentRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentService {

    private final CommentRepository commentRepository;
    private final BlogRepository blogRepository;

    public CommentService(CommentRepository commentRepository, BlogRepository blogRepository) {
        this.commentRepository = commentRepository;
        this.blogRepository = blogRepository;
    }

    // 댓글 생성
    public Comment save(Long articleId, AddCommentRequest request) {
        Article article = blogRepository.findById(articleId)
                .orElseThrow(() -> new IllegalArgumentException("해당 ID의 게시글이 없습니다. ID: " + articleId));

        Comment comment = request.toEntity(article);
        return commentRepository.save(comment);
    }

    // 게시글의 댓글 전체 조회
    public List<Comment> findByArticleId(Long articleId) {
        return commentRepository.findByArticleId(articleId);
    }

    // 댓글 단건 조회
    public Comment findById(Long commentId) {
        return commentRepository.findById(commentId)
                .orElseThrow(() -> new IllegalArgumentException("해당 ID의 댓글이 없습니다. ID: " + commentId));
    }

    // 댓글 수정
    @Transactional
    public Comment update(Long commentId, UpdateCommentRequest request) {
        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new IllegalArgumentException("해당 ID의 댓글이 없습니다. ID: " + commentId));

        comment.updateBody(request.getBody());
        return comment;
    }

    // 댓글 삭제
    public void delete(Long commentId) {
        commentRepository.deleteById(commentId);
    }

}
