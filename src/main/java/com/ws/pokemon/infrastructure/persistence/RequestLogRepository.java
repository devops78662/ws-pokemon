package com.ws.pokemon.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Interface RequestLogRepository.
 */
public interface RequestLogRepository extends JpaRepository<RequestLog, Long> {
}
