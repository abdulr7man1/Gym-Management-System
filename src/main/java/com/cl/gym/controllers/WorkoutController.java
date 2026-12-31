package com.cl.gym.controllers;

import com.cl.gym.dto.WorkoutDTO;
import com.cl.gym.services.WorkoutService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/workout")
public class WorkoutController {
    private final WorkoutService service;

    public WorkoutController(WorkoutService service) {
        this.service = service;
    }

    @PostMapping("/add")
    @ResponseStatus(HttpStatus.CREATED)
    public WorkoutDTO add(@Valid @RequestBody WorkoutDTO dto) {
        return service.add(dto);
    }

    @GetMapping("/getAll")
    public List<WorkoutDTO> getAll() {
        return service.getAll();
    }

    @GetMapping("/getById")
    public WorkoutDTO getById(@RequestParam Long id) {
        return service.getById(id);
    }

    @PutMapping("/update")
    public WorkoutDTO update(@RequestParam Long id, @Valid @RequestBody WorkoutDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/delete")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@RequestParam Long id) {
        service.delete(id);
    }

    @GetMapping("/byMember")
    public List<WorkoutDTO> byMember(@RequestParam Long memberId) {
        return service.getByMember(memberId);
    }

    @GetMapping("/byTrainer")
    public List<WorkoutDTO> byTrainer(@RequestParam Long trainerId) {
        return service.getByTrainer(trainerId);
    }
}
