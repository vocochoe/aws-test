package est.budget.controller;

import est.budget.domain.Comment;
import est.budget.dto.AddCommentRequest;
import est.budget.dto.CommentResponse;
import est.budget.dto.UpdateCommentRequest;
import est.budget.service.CommentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CommentController {

    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    // 1댓글 생성
    @PostMapping("/articles/{articleId}/comments")
    public ResponseEntity<CommentResponse> addComment(@PathVariable Long articleId,
                                                      @RequestBody AddCommentRequest request) {
        Comment savedComment = commentService.save(articleId, request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new CommentResponse(savedComment));
    }

    // 특정 게시글의 댓글 리스트 조회
    @GetMapping("/articles/{articleId}/comments")
    public ResponseEntity<List<CommentResponse>> findCommentsByArticleId(@PathVariable Long articleId) {
        List<CommentResponse> comments = commentService.findByArticleId(articleId)
                .stream()
                .map(CommentResponse::new)
                .toList();

        return ResponseEntity.status(HttpStatus.OK)
                .body(comments);
    }

    // 댓글 단건 조회
    @GetMapping("/comments/{commentId}")
    public ResponseEntity<CommentResponse> findCommentById(@PathVariable Long commentId) {
        Comment comment = commentService.findById(commentId);

        return ResponseEntity.status(HttpStatus.OK)
                .body(new CommentResponse(comment));
    }

    // 댓글 수정
    @PutMapping("/comments/{commentId}")
    public ResponseEntity<CommentResponse> updateComment(@PathVariable Long commentId,
                                                         @RequestBody UpdateCommentRequest request) {
        Comment updatedComment = commentService.update(commentId, request);

        return ResponseEntity.status(HttpStatus.OK)
                .body(new CommentResponse(updatedComment));
    }

    // 댓글 삭제
    @DeleteMapping("/comments/{commentId}")
    public ResponseEntity<Void> deleteComment(@PathVariable Long commentId) {
        commentService.delete(commentId);

        return ResponseEntity.ok().build();
    }

}
