package est.budget.controller;


import com.fasterxml.jackson.databind.ObjectMapper;
import est.budget.domain.Article;
import est.budget.dto.AddArticleRequest;
import est.budget.dto.UpdateArticleRequest;
import est.budget.repository.BlogRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class BlogControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private WebApplicationContext webApplicationContext;

    @Autowired
    private BlogRepository blogRepository;

    @BeforeEach
    public void mockMvcSetUp() {
        this.mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
        blogRepository.deleteAll();
    }

    @DisplayName("블로그 글 추가 성공")
    @Test
    public void addAriticle() throws Exception {
        // given
        String url = "/api/articles";
        String title = "title";
        String content = "contents";
        AddArticleRequest request = new AddArticleRequest(title, content);

        // 객체를 JSON으로 직렬화
        String requestBody = objectMapper.writeValueAsString(request);

        // when : API 요청
        ResultActions result = mockMvc.perform(post(url)
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .content(requestBody));


        // then
        result.andExpect(status().isCreated());

        List<Article> articleList = blogRepository.findAll();
        System.out.println(">>>> 저장된 데이터: " + articleList.toString());

        assertThat(articleList.size()).isEqualTo(1);
        assertThat(articleList.get(0).getTitle()).isEqualTo(title);
        assertThat(articleList.get(0).getContent()).isEqualTo(content);
    }

    @DisplayName("블로그 글 전체 조회 성공")
    @Test
    public void testFindAll() throws Exception {
        // given
        final String url = "/api/articles";
        final String title = "제목";
        final String content = "내용";
        Article article = blogRepository.save(new Article(title, content));

        // when
        ResultActions result = mockMvc.perform(get(url));

        // then : 정상적으로 요청이 되었는지 검증
        result.andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value(article.getTitle()))
                .andExpect(jsonPath("$[0].content").value(article.getContent()));
    }

    @Test
    @DisplayName("블로그 글 단건 조회 성공")
    public void testFindById() throws Exception {
        // given
        final String title = "제목";
        final String content = "내용";

        Article article = blogRepository.save(new Article(title, content));
        final String url = "/api/articles/" + article.getId();

        // when
        ResultActions result = mockMvc.perform(get(url));

        // then
        result.andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(article.getId()))
                .andExpect(jsonPath("$.title").value(article.getTitle()))
                .andExpect(jsonPath("$.content").value(article.getContent()));
    }


    @DisplayName("블로그 글 삭제 성공")
    @Test
    public void testDeleteArticle() throws Exception {
        // given
        final String url = "/api/articles/{id}";
        String title = "제목1";
        String content = "내용1";

        Article article = blogRepository.save(new Article(title, content));
        Long savedId = article.getId();

        // when
        mockMvc.perform(delete(url, savedId)).andExpect(status().isOk());

        // then
        List<Article> afterDeleteList = blogRepository.findAll();
        assertThat(afterDeleteList).isEmpty();
    }


    @DisplayName("블로그 글 전체 삭제 성공")
    @Test
    public void testDeleteAllArticles() throws Exception {
        // given
        blogRepository.save(new Article("제목1", "내용1"));
        blogRepository.save(new Article("제목2", "내용2"));

        // when
        mockMvc.perform(delete("/api/articles"))
                .andExpect(status().isOk());

        // then
        List<Article> afterDeleteList = blogRepository.findAll();
        assertThat(afterDeleteList).isEmpty();
    }

    @DisplayName("블로그 수정 성공")
    @Test
    public void updateArticle() throws Exception {
        // given
        String url = "/api/articles/{id}";
        String title = "제목";
        String content = "내용";
        Article article = blogRepository.save(new Article(title, content));

        String modifiedTitle = "제목수정";
        String modifiedContent = "내용수정";
        UpdateArticleRequest request = new UpdateArticleRequest(modifiedTitle, modifiedContent);

        // when
        ResultActions result = mockMvc.perform(put(url, article.getId())
                .content(objectMapper.writeValueAsString(request))
                .contentType(MediaType.APPLICATION_JSON_VALUE));

        // then
        result.andExpect(status().isOk());

        Article afterModifiedArticle = blogRepository.findById(article.getId())
                .orElseThrow(() -> new IllegalArgumentException());
        assertThat(afterModifiedArticle.getTitle()).isEqualTo(modifiedTitle);
        assertThat(afterModifiedArticle.getContent()).isEqualTo(modifiedContent);

    }

    @DisplayName("400 예외 확인 테스트")
    @Test
    public void updateArticleBadRequest() throws Exception {
        // given : 존재하지 않는 id 설정
        Long invalidId = 0L;
        UpdateArticleRequest request = new UpdateArticleRequest("updateTitle", "updateContent");
        String requestBody = new ObjectMapper().writeValueAsString(request);

        // when
        ResultActions resultActions = mockMvc.perform(put("/api/articles/{id}", invalidId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestBody));

        // then : 400 BAD_REQUEST 응답 확인
        resultActions.andExpect(status().isBadRequest());
    }
}