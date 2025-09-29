package com.ws.pokemon.infrastructure.persistence;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

/**
 * Class RequestLog.
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "TA_LOGS")
public class RequestLog {

    /**
     * Field id of type Long.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Field ip of type String.
     */
    private String ip;

    /**
     * Field requestDate of type LocalDateTime.
     */
    private LocalDateTime requestDate;

    /**
     * Field method of type String.
     */
    private String method;

    /**
     * Field duration of type Long.
     */
    private Long duration;

    /**
     * Field requestPayload of type String.
     */
    @Lob
    private String requestPayload;

    /**
     * Field responsePayload of type String.
     */
    @Lob
    private String responsePayload;
}
