package com.ws.pokemon.unit;

import com.ws.pokemon.infrastructure.persistence.RequestLog;
import com.ws.pokemon.infrastructure.persistence.RequestLogRepository;
import com.ws.pokemon.infrastructure.rest.LogsController;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import java.time.LocalDateTime;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Class LogsControllerTest.
 */
class LogsControllerTest {

    /**
     * Method returnsPagedLogs with no parameters.
     */
    @Test
    void returnsPagedLogs() {
        // Arrange
        RequestLogRepository repo = Mockito.mock(RequestLogRepository.class);
        LogsController ctrl = new LogsController(repo);
        RequestLog sample = RequestLog.builder().id(1L).ip("127.0.0.1").requestDate(LocalDateTime.now()).method("GET").duration(10L).requestPayload("{}").responsePayload("{}").build();
        Mockito.when(repo.findAll(PageRequest.of(0, 2, Sort.by("id").descending()))).thenReturn(new PageImpl<>(List.of(sample)));
        // Act
        var page = ctrl.all(0, 2);
        // Assert
        assertEquals(1, page.getContent().size());
        assertEquals(1L, page.getContent().get(0).getId());
    }
}
