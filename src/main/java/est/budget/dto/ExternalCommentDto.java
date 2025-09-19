package est.budget.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class ExternalCommentDto {
    private Long id;
    private Long postId;
    private String body;
}
