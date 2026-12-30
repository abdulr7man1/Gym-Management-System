package com.cl.gym.repositories;

import com.cl.gym.entities.Subscription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.time.LocalDate;

public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {
    List<Subscription> findByMemberId(Long memberId);
    List<Subscription> findByEndDateBefore(LocalDate date);
    List<Subscription> findByStartDateLessThanEqualAndEndDateGreaterThanEqual(LocalDate start, LocalDate end);

    @Query("""
        select count(s) from Subscription s
        where s.member.id = :memberId
        and s.startDate <= :endDate and s.endDate >= :startDate
        and (:ignoreId is null or s.id <> :ignoreId)
        """)
    long countOverlaps(@Param("memberId") Long memberId,
                       @Param("startDate") LocalDate start,
                       @Param("endDate") LocalDate end,
                       @Param("ignoreId") Long ignoreId);
}
