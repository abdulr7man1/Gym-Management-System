package com.cl.gym.services;

import com.cl.gym.dto.WorkoutDTO;
import com.cl.gym.entities.*;
import com.cl.gym.repositories.*;
import com.cl.gym.exceptions.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.time.LocalDate;

@Service
@Transactional(readOnly = true)
public class WorkoutService {
    private final WorkoutRepository repository;
    private final MemberRepository memberRepository;
    private final TrainerRepository trainerRepository;

    public WorkoutService(WorkoutRepository repository, MemberRepository memberRepository, TrainerRepository trainerRepository) {
        this.repository = repository;
        this.memberRepository = memberRepository;
        this.trainerRepository = trainerRepository;
    }

    @Transactional
    public WorkoutDTO add(WorkoutDTO dto) {
        Workout entity = new Workout();
        apply(entity, dto);
        return WorkoutDTO.convertToDTO(repository.save(entity));
    }

    public List<WorkoutDTO> getAll() {
        return WorkoutDTO.convertToDTO(repository.findAll());
    }

    public WorkoutDTO getById(Long id) {
        return WorkoutDTO.convertToDTO(find(id));
    }

    @Transactional
    public WorkoutDTO update(Long id, WorkoutDTO dto) {
        Workout entity = find(id);
        apply(entity, dto);
        return WorkoutDTO.convertToDTO(repository.save(entity));
    }

    @Transactional
    public void delete(Long id) {
        repository.delete(find(id));
        repository.flush();
    }

    private Workout find(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Workout not found: " + id));
    }

    private void apply(Workout entity, WorkoutDTO dto) {
        Member member = memberRepository.findById(dto.getMemberId())
                .orElseThrow(() -> new ResourceNotFoundException("Member not found: " + dto.getMemberId()));
        Trainer trainer = trainerRepository.findById(dto.getTrainerId())
                .orElseThrow(() -> new ResourceNotFoundException("Trainer not found: " + dto.getTrainerId()));
        entity.setMember(member);
        entity.setTrainer(trainer);
        entity.setName(dto.getName().trim());
        entity.setWorkoutDate(dto.getWorkoutDate());
        entity.setDurationMinutes(dto.getDurationMinutes());
        entity.setNotes(dto.getNotes());
    }

    public List<WorkoutDTO> getByMember(Long memberId) {
        if (!memberRepository.existsById(memberId)) throw new ResourceNotFoundException("Member not found: " + memberId);
        return WorkoutDTO.convertToDTO(repository.findByMemberId(memberId));
    }

    public List<WorkoutDTO> getByTrainer(Long trainerId) {
        if (!trainerRepository.existsById(trainerId)) throw new ResourceNotFoundException("Trainer not found: " + trainerId);
        return WorkoutDTO.convertToDTO(repository.findByTrainerId(trainerId));
    }
}
