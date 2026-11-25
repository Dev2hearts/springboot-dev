package me.jspark.springdev.controller;

import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDate;
import java.util.List;

@Controller
public class ExampleController {
    @GetMapping("/thymeleaf/example")
    public String thymeleafExample(){
        return "example";
    }

    @GetMapping("/thymeleaf/exmaple2")
    public String thymeleafExample2(Model model){
        Person person = new Person();
        person.setName("홍길동");
        person.setAge(20);
        person.setHobbies(List.of("운동", "독서", "영화감상", "음악감상"));
        person.setBlogId(1L);
        model.addAttribute(person);
        model.addAttribute("today", LocalDate.now());
        return "example";
    }
}

@Getter
@Setter
class Person {
    private String name;
    private int age;
    private List<String> hobbies;
    private Long blogId;
}
