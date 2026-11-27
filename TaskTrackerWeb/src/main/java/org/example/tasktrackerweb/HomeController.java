package org.example.tasktrackerweb;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Tag(name = "Home API Controller", description = "Home Controller")
public class HomeController {
    @GetMapping("/")
    public String hello() {
        return "<h1>Hello, welcome to Task Tracker!</h1>" +
                "<ul>" +
                "<li>For API Documentation, visit /v3/api-docs</li>" +
                "<li>For Swagger UI, visit /swagger-ui/index.html</li>" +
                "<li>For managing your tasks, target your APIs at /tasks</li>" +
                "</ul>";
    }

}
