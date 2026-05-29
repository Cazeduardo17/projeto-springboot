package demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String home() {
        return "Olá, Spring Boot!";
    }

    @GetMapping("/sobre")
    public String sobre() {
        return "Meu primeiro projeto Spring Boot";
    }

    @GetMapping("/aluno")
    public String aluno() {
        return "Carlos Eduardo";
    }

}