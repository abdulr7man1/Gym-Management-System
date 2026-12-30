package com.cl.gym.services;

import com.cl.gym.dto.MemberDTO;
import com.cl.gym.entities.*;
import com.cl.gym.repositories.*;
import com.cl.gym.exceptions.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.time.LocalDate;

@Service
@Transactional(readOnly = true)
public class MemberService {
    private final MemberRepository repository;
    private final TrainerRepository trainerRepository;

    public MemberService(MemberRepository repository, TrainerRepository trainerRepository) {
        this.repository = repository;
        this.trainerRepository = trainerRepository;
    }

    @Transactional
    public MemberDTO add(MemberDTO dto) {
        Member entity = new Member();
        apply(entity, dto);
        return MemberDTO.convertToDTO(repository.save(entity));
    }

    public List<MemberDTO> getAll() {
        return MemberDTO.convertToDTO(repository.findAll());
    }

    public MemberDTO getById(Long id) {
        return MemberDTO.convertToDTO(find(id));
    }

    @Transactional
    public MemberDTO update(Long id, MemberDTO dto) {
        Member entity = find(id);
        apply(entity, dto);
        return MemberDTO.convertToDTO(repository.save(entity));
    }

    @Transactional
    public void delete(Long id) {
        repository.delete(find(id));
        repository.flush();
    }

    private Member find(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Member not found: " + id));
    }

    private void apply(Member entity, MemberDTO dto) {
        entity.setName(dto.getName().trim());
        entity.setEmail(dto.getEmail().trim().toLowerCase(java.util.Locale.ROOT));
        entity.setPhone(dto.getPhone().trim());
        entity.setTrainer(dto.getTrainerId() == null ? null : trainerRepository.findById(dto.getTrainerId())
                .orElseThrow(() -> new ResourceNotFoundException("Trainer not found: " + dto.getTrainerId())));
    }

    public List<MemberDTO> getByTrainer(Long trainerId) {
        if (!trainerRepository.existsById(trainerId)) throw new ResourceNotFoundException("Trainer not found: " + trainerId);
        return MemberDTO.convertToDTO(repository.findByTrainerId(trainerId));
    }

    @Transactional
    public MemberDTO assignTrainer(Long memberId, Long trainerId) {
        Member member = find(memberId);
        Trainer trainer = trainerRepository.findById(trainerId)
                .orElseThrow(() -> new ResourceNotFoundException("Trainer not found: " + trainerId));
        member.setTrainer(trainer);
        return MemberDTO.convertToDTO(repository.save(member));
    }
}
