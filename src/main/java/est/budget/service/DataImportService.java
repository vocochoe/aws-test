package est.budget.service;

import est.budget.domain.Article;
import est.budget.domain.Comment;
import est.budget.dto.ExternalArticleDto;
import est.budget.dto.ExternalCommentDto;
import est.budget.repository.BlogRepository;
import est.budget.repository.CommentRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;

@Service
public class DataImportService {

    private final BlogRepository blogRepository;
    private final CommentRepository commentRepository;
    private final RestTemplate restTemplate = new RestTemplate();

    public DataImportService(BlogRepository blogRepository, CommentRepository commentRepository) {
        this.blogRepository = blogRepository;
        this.commentRepository = commentRepository;
    }

    // Article 데이터 불러오기
    public void importArticles() {
        String url = "https://jsonplaceholder.typicode.com/posts";
        ExternalArticleDto[] response = restTemplate.getForObject(url, ExternalArticleDto[].class);

        if (response != null) {
            Arrays.stream(response).forEach(dto -> {
                Article article = Article.builder()
                        .title(dto.getTitle())
                        .content(dto.getBody())
                        .build();

                blogRepository.save(article);
            });
        }
    }

    // Comment 데이터 불러오기
    public void importComments() {
        String url = "https://jsonplaceholder.typicode.com/comments";
        ExternalCommentDto[] response = restTemplate.getForObject(url, ExternalCommentDto[].class);

        if (response != null) {
            Arrays.stream(response).forEach(dto -> {
                Article article = blogRepository.findById(dto.getPostId())
                        .orElse(null);

                if (article != null) {
                    Comment comment = Comment.builder()
                            .body(dto.getBody())
                            .article(article)
                            .build();

                    commentRepository.save(comment);
                }
            });
        }
    }
}
