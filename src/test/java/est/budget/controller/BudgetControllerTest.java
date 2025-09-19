package est.budget.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import est.budget.domain.Budget;
import est.budget.dto.AddBudgetRequest;
import est.budget.dto.UpdateBudgetRequest;
import est.budget.repository.BudgetRepository;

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

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class BudgetControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private WebApplicationContext context;

    @Autowired
    private BudgetRepository budgetRepository;

    @BeforeEach
    void setUp() {
        this.mockMvc = MockMvcBuilders.webAppContextSetup(context).build();
        budgetRepository.deleteAll();
    }

    @DisplayName("가계부 항목 추가 성공")
    @Test
    public void testAddBudget() throws Exception {
        // given
        String url = "/api/budget";
        String title = "점심 식사";
        int amount = 12000;
        LocalDate date = LocalDate.of(2025, 9, 4);

        AddBudgetRequest request = new AddBudgetRequest(title, amount, date);

        String requestBody = objectMapper.writeValueAsString(request);

        // when
        ResultActions result = mockMvc.perform(post(url)
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .content(requestBody));

        // then
        result.andExpect(status().isCreated());

        List<Budget> budgetList = budgetRepository.findAll();
        System.out.println(">>>> 저장된 데이터: " + budgetList.toString());

        assertThat(budgetList.size()).isEqualTo(1);
        assertThat(budgetList.get(0).getTitle()).isEqualTo(title);
        assertThat(budgetList.get(0).getAmount()).isEqualTo(amount);
        assertThat(budgetList.get(0).getDate()).isEqualTo(date);
    }

    @DisplayName("가계부 전체 조회 성공")
    @Test
    void testFindAll() throws Exception {
        // given
        Budget budget = budgetRepository.save(new Budget("점심", 8000, LocalDate.now()));

        // when
        ResultActions result = mockMvc.perform(get("/api/budget"));

        // then
        result.andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("점심"))
                .andExpect(jsonPath("$[0].amount").value(8000));
    }

    @DisplayName("가계부 단건 조회 성공")
    @Test
    void testFindById() throws Exception {
        // given
        Budget budget = budgetRepository.save(new Budget("택시", 12000, LocalDate.now()));

        // when
        ResultActions result = mockMvc.perform(get("/api/budget/{id}", budget.getId()));

        // then
        result.andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("택시"))
                .andExpect(jsonPath("$.amount").value(12000));
    }

    @DisplayName("가계부 단건 삭제 성공")
    @Test
    void testDeleteById() throws Exception {
        // given
        Budget budget = budgetRepository.save(new Budget("저녁", 15000, LocalDate.now()));

        // when
        mockMvc.perform(delete("/api/budget/{id}", budget.getId()))
                .andExpect(status().isOk());

        // then
        assertThat(budgetRepository.findAll()).isEmpty();
    }

    @DisplayName("가계부 전체 삭제 성공")
    @Test
    void testDeleteAll() throws Exception {
        // given
        budgetRepository.save(new Budget("커피", 4500, LocalDate.now()));
        budgetRepository.save(new Budget("간식", 2000, LocalDate.now()));

        // when
        mockMvc.perform(delete("/api/budget"))
                .andExpect(status().isOk());

        // then
        assertThat(budgetRepository.findAll()).isEmpty();
    }

    @DisplayName("가계부 수정 성공")
    @Test
    void testUpdate() throws Exception {
        // given
        Budget budget = budgetRepository.save(new Budget("아침", 5000, LocalDate.now()));
        UpdateBudgetRequest request = new UpdateBudgetRequest("아침 수정", 6000, LocalDate.now());

        // when
        ResultActions result = mockMvc.perform(put("/api/budget/{id}", budget.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)));

        // then
        result.andExpect(status().isOk());

        Budget updated = budgetRepository.findById(budget.getId()).get();
        assertThat(updated.getTitle()).isEqualTo("아침 수정");
        assertThat(updated.getAmount()).isEqualTo(6000);
    }
}