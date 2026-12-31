package com.cl.gym.services;

import com.cl.gym.dto.SubscriptionDTO;
import com.cl.gym.entities.*;
import com.cl.gym.repositories.*;
import com.cl.gym.exceptions.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.time.LocalDate;

@Service
@Transactional(readOnly = true)
public class SubscriptionService {
    private final SubscriptionRepository repository;
    private final MemberRepository memberRepository;

    public SubscriptionService(SubscriptionRepository repository, MemberRepository memberRepository) {
        this.repository = repository;
        this.memberRepository = memberRepository;
    }

    @Transactional
    public SubscriptionDTO add(SubscriptionDTO dto) {
        Subscription entity = new Subscription();
        apply(entity, dto);
        return SubscriptionDTO.convertToDTO(repository.save(entity));
    }

    public List<SubscriptionDTO> getAll() {
        return SubscriptionDTO.convertToDTO(repository.findAll());
    }

    public SubscriptionDTO getById(Long id) {
        return SubscriptionDTO.convertToDTO(find(id));
    }

    @Transactional
    public SubscriptionDTO update(Long id, SubscriptionDTO dto) {
        Subscription entity = find(id);
        apply(entity, dto);
        return SubscriptionDTO.convertToDTO(repository.save(entity));
    }

    @Transactional
    public void delete(Long id) {
        repository.delete(find(id));
        repository.flush();
    }

    private Subscription find(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Subscription not found: " + id));
    }

    private void apply(Subscription entity, SubscriptionDTO dto) {
        if (dto.getEndDate().isBefore(dto.getStartDate())) {
            throw new BusinessException("End date cannot be before start date.");
        }
        Member member = memberRepository.findById(dto.getMemberId())
                .orElseThrow(() -> new ResourceNotFoundException("Member not found: " + dto.getMemberId()));
        if (repository.countOverlaps(member.getId(), dto.getStartDate(), dto.getEndDate(), entity.getId()) > 0) {
            throw new BusinessException("This member already has a subscription overlapping these dates.");
        }
        entity.setMember(member);
        entity.setStartDate(dto.getStartDate());
        entity.setEndDate(dto.getEndDate());
        entity.setAmount(dto.getAmount());
    }

    public List<SubscriptionDTO> getByMember(Long memberId) {
        if (!memberRepository.existsById(memberId)) throw new ResourceNotFoundException("Member not found: " + memberId);
        return SubscriptionDTO.convertToDTO(repository.findByMemberId(memberId));
    }

    public List<SubscriptionDTO> getActive() {
        LocalDate today = LocalDate.now();
        return SubscriptionDTO.convertToDTO(repository.findByStartDateLessThanEqualAndEndDateGreaterThanEqual(today, today));
    }

    public List<SubscriptionDTO> getExpired() {
        return SubscriptionDTO.convertToDTO(repository.findByEndDateBefore(LocalDate.now()));
    }
}
