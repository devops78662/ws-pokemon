package com.ws.pokemon.infrastructure.rest;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.ws.pokemon.infrastructure.persistence.RequestLog;
import com.ws.pokemon.infrastructure.persistence.RequestLogRepository;

/**
 * Class LogsController.
 */
@RestController
@RequestMapping("/observability/logs")
public class LogsController {

    /**
     * Field repo of type RequestLogRepository.
     */
    private final RequestLogRepository repo;

    /**
     * Constructor of LogsController.
     *
     * @param repo RequestLogRepository
     */
    public LogsController(RequestLogRepository repo) {
        this.repo = repo;
    }

    /**
     * Method all with parameters: int page, int size.
     *
     * @param page int
     * @param size int
     * @return Page<RequestLog>
     */
    @GetMapping
    public Page<RequestLog> all(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        return repo.findAll(PageRequest.of(page, size, Sort.by("id").descending()));
    }
}
