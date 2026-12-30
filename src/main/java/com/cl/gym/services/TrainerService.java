package com.cl.gym.services;

import com.cl.gym.dto.TrainerDTO;
import com.cl.gym.entities.*;
import com.cl.gym.repositories.*;
import com.cl.gym.exceptions.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.time.LocalDate;

@Service
@Transactional(readOnly = true)
public class TrainerService {
    private final TrainerRepository repository;


    public TrainerService(TrainerRepository repository) {
        this.repository = repository;

    }

    @Transactional
    public TrainerDTO add(TrainerDTO dto) {
        Trainer entity = new Trainer();
        apply(entity, dto);
        return TrainerDTO.convertToDTO(repository.save(entity));
    }

    public List<TrainerDTO> getAll() {
        return TrainerDTO.convertToDTO(repository.findAll());
    }

    public TrainerDTO getById(Long id) {
        return TrainerDTO.convertToDTO(find(id));
    }

    @Transactional
    public TrainerDTO update(Long id, TrainerDTO dto) {
        Trainer entity = find(id);
        apply(entity, dto);
        return TrainerDTO.convertToDTO(repository.save(entity));
    }

    @Transactional
    public void delete(Long id) {
        repository.delete(find(id));
        repository.flush();
    }

    private Trainer find(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Trainer not found: " + id));
    }

    private void apply(Trainer entity, TrainerDTO dto) {
        entity.setName(dto.getName().trim());
        entity.setPhone(dto.getPhone().trim());
        entity.setSpecialization(dto.getSpecialization().trim());
    }
}
