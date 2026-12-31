package com.cl.gym.controllers;

import com.cl.gym.dto.TrainerDTO;
import com.cl.gym.services.TrainerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/trainer")
public class TrainerController {
    private final TrainerService service;

    public TrainerController(TrainerService service) {
        this.service = service;
    }

    @PostMapping("/add")
    @ResponseStatus(HttpStatus.CREATED)
    public TrainerDTO add(@Valid @RequestBody TrainerDTO dto) {
        return service.add(dto);
    }

    @GetMapping("/getAll")
    public List<TrainerDTO> getAll() {
        return service.getAll();
    }

    @GetMapping("/getById")
    public TrainerDTO getById(@RequestParam Long id) {
        return service.getById(id);
    }

    @PutMapping("/update")
    public TrainerDTO update(@RequestParam Long id, @Valid @RequestBody TrainerDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/delete")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@RequestParam Long id) {
        service.delete(id);
    }
}
