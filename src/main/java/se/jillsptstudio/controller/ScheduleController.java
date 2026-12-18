package se.jillsptstudio.controller;


import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import se.jillsptstudio.dto.ClassSessionResponse;
import se.jillsptstudio.service.ClassSessionService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/schedule")
public class ScheduleController {


    private final ClassSessionService service;

    public ScheduleController(ClassSessionService service) {
        this.service = service;
    }

    @GetMapping
    public List<ClassSessionResponse> getWeek(
            @RequestParam("monday") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)LocalDate monday,
            @RequestParam(value = "typeId", required = false) Long typeId,
            @RequestParam(value = "coachId", required = false) Long coachId,
            @RequestParam(value = "level", required = false) String level,
            @RequestParam(value = "search", required = false) String search) {
        return service.getWeekResponses(monday, typeId, coachId, level, search);
    }


    @GetMapping("/{id}")
    public ClassSessionResponse getSession(@PathVariable("id") Long id) {
        return service.getSessionResponse(id);
    }
}
