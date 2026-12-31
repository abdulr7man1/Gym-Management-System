package com.cl.gym.controllers;

import com.cl.gym.dto.MemberDTO;
import com.cl.gym.services.MemberService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/member")
public class MemberController {
    private final MemberService service;

    public MemberController(MemberService service) {
        this.service = service;
    }

    @PostMapping("/add")
    @ResponseStatus(HttpStatus.CREATED)
    public MemberDTO add(@Valid @RequestBody MemberDTO dto) {
        return service.add(dto);
    }

    @GetMapping("/getAll")
    public List<MemberDTO> getAll() {
        return service.getAll();
    }

    @GetMapping("/getById")
    public MemberDTO getById(@RequestParam Long id) {
        return service.getById(id);
    }

    @PutMapping("/update")
    public MemberDTO update(@RequestParam Long id, @Valid @RequestBody MemberDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/delete")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@RequestParam Long id) {
        service.delete(id);
    }

    @GetMapping("/byTrainer")
    public List<MemberDTO> byTrainer(@RequestParam Long trainerId) {
        return service.getByTrainer(trainerId);
    }

    @PutMapping("/assignTrainer")
    public MemberDTO assignTrainer(@RequestParam Long memberId, @RequestParam Long trainerId) {
        return service.assignTrainer(memberId, trainerId);
    }
}
