package est.budget.controller;

import est.budget.domain.Person;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDateTime;
import java.util.List;

@Controller
public class PageController {
    @GetMapping("/thymeleaf/example")
    public String thymeleafExample(Model model) {
        Person person = new Person();
        person.setId(1L);
        person.setName("김자바");
        person.setAge(20);
        person.setHobbies(List.of("줄넘기", "멀리뛰기","운동"));

        Person test = new Person();
        test.setId(2L);
        test.setName("김테스트");
        test.setAge(50);
        test.setHobbies(List.of("test1", "test2"));

        model.addAttribute("person", person);
        model.addAttribute("test", test);
        model.addAttribute("today", LocalDateTime.now());

        return "examplePage";
    }
}