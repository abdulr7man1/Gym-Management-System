package com.cl.gym.controllers;

import com.cl.gym.dto.SubscriptionDTO;
import com.cl.gym.services.SubscriptionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/subscription")
public class SubscriptionController {
    private final SubscriptionService service;

    public SubscriptionController(SubscriptionService service) {
        this.service = service;
    }

    @PostMapping("/add")
    @ResponseStatus(HttpStatus.CREATED)
    public SubscriptionDTO add(@Valid @RequestBody SubscriptionDTO dto) {
        return service.add(dto);
    }

    @GetMapping("/getAll")
    public List<SubscriptionDTO> getAll() {
        return service.getAll();
    }

    @GetMapping("/getById")
    public SubscriptionDTO getById(@RequestParam Long id) {
        return service.getById(id);
    }

    @PutMapping("/update")
    public SubscriptionDTO update(@RequestParam Long id, @Valid @RequestBody SubscriptionDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/delete")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@RequestParam Long id) {
        service.delete(id);
    }

    @GetMapping("/byMember")
    public List<SubscriptionDTO> byMember(@RequestParam Long memberId) {
        return service.getByMember(memberId);
    }

    @GetMapping("/active")
    public List<SubscriptionDTO> active() {
        return service.getActive();
    }

    @GetMapping("/expired")
    public List<SubscriptionDTO> expired() {
        return service.getExpired();
    }
}
