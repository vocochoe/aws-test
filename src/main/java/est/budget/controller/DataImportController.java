package est.budget.controller;

import est.budget.service.DataImportService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/import")
public class DataImportController {

    private final DataImportService dataImportService;

    public DataImportController(DataImportService dataImportService) {
        this.dataImportService = dataImportService;
    }

    @PostMapping("/articles")
    public ResponseEntity<String> importArticles() {
        dataImportService.importArticles();

        return ResponseEntity.ok("게시글 데이터 저장 완료");
    }

    @PostMapping("/comments")
    public ResponseEntity<String> importComments() {
        dataImportService.importComments();

        return ResponseEntity.ok("댓글 데이터 저장 완료");
    }
}
