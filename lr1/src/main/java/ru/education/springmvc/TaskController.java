package ru.education.springmvc;

import java.time.OffsetDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping(produces = MediaType.TEXT_PLAIN_VALUE + ";charset=UTF-8")
public class TaskController {

    @GetMapping("/about")
    public String about() {
        return "Михаил Яшин, РИМ-250950";
    }

    @GetMapping("/time")
    public String time() {
        return OffsetDateTime.now().toString();
    }

    @GetMapping("/repeat")
    public String repeat(
            @RequestParam(name = "text") String text,
            @RequestParam(name = "count") int count) {
        if (count < 0 || (long) text.length() * count > 1_000_000) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }
        return text.repeat(count);
    }
}
