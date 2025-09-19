package est.budget.service;

import est.budget.domain.Article;
import est.budget.dto.AddArticleRequest;
import est.budget.dto.UpdateArticleRequest;
import est.budget.repository.BlogRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BlogService {

    private final BlogRepository blogRepository;

    public BlogService(BlogRepository blogRepository) {
        this.blogRepository = blogRepository;
    }

    public Article save(AddArticleRequest request) {
        return blogRepository.save(request.toEntity());
    }

    public List<Article> findAll() {
        return blogRepository.findAll();
    }

    public Article findById(Long id) {
        return blogRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("해당 ID의 글이 없습니다. ID: " + id));
    }

    public void delete(Long id) {
        blogRepository.deleteById(id);
    }

    public void deleteAll() {
        blogRepository.deleteAll();
    }

    @Transactional
    public Article update(Long id, UpdateArticleRequest request) {
        Article article = blogRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("not found " + id)); // 500 Error

        article.update(request.getTitle(), request.getContent());
        return article;
        // return blogRepository.save(article);
    }
}