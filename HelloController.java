package com.example.demo.api;

import org.springframework.web.bind.annotation.*;
import java.time.*;

@RestController
@RequestMapping("/api")
public class HelloController {

  @GetMapping("/hello")
  public HelloResp hello(@RequestParam(defaultValue = "pan") String name) {
    return new HelloResp("hello, " + name, OffsetDateTime.now().toString());
  }

  public record HelloResp(String message, String ts) {}
}
