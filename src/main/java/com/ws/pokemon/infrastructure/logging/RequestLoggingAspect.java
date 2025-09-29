package com.ws.pokemon.infrastructure.logging;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ws.pokemon.infrastructure.persistence.RequestLog;
import com.ws.pokemon.infrastructure.persistence.RequestLogRepository;
import java.time.LocalDateTime;
import java.util.Optional;

/**
 * Class RequestLoggingAspect.
 */
@Slf4j
@Aspect
@Component
public class RequestLoggingAspect {

	/**
	 * Field repo of type RequestLogRepository.
	 */
	private final RequestLogRepository repo;

	/**
	 * Field http of type HttpServletRequest.
	 */
	private final HttpServletRequest http;

	/**
	 * Constructor of RequestLoggingAspect.
	 *
	 * @param repo RequestLogRepository
	 * @param http HttpServletRequest
	 */
	public RequestLoggingAspect(RequestLogRepository repo, HttpServletRequest http) {
		this.repo = repo;
		this.http = http;
	}

	/**
	 * Method log with parameters: ProceedingJoinPoint pjp.
	 *
	 * @param pjp ProceedingJoinPoint
	 * @return Object
	 * @throws Throwable
	 */
	@Around("execution(* com.ws.pokemon.infrastructure.soap.PokemonEndpoint.*(..))")
	public Object log(ProceedingJoinPoint pjp) throws Throwable {
		long t0 = System.currentTimeMillis();
		String ip = Optional.ofNullable(http.getHeader("X-Forwarded-For")).orElseGet(http::getRemoteAddr);
		String method = pjp.getSignature().getName();
		Object req = pjp.getArgs()[0];
		Object result = null;
		Throwable err = null;
		ObjectMapper objectMapper = new ObjectMapper();
		try {
			result = pjp.proceed();
			return result;
		} catch (Throwable e) {
			err = e;
			throw e;
		} finally {
			RequestLog bitacora = new RequestLog();
			bitacora.setIp(ip);
			bitacora.setRequestDate(LocalDateTime.now());
			bitacora.setMethod(method);
			bitacora.setDuration(System.currentTimeMillis() - t0);
			bitacora.setRequestPayload(objectMapper.writeValueAsString(req));
			bitacora.setResponsePayload(getResponsePayload(objectMapper.writeValueAsString(result), err));
			log.info("Bitacora Log : {}", bitacora);
			repo.save(bitacora);
		}
	}

	/**
	 * Method getResponsePayload with parameters: String result, Throwable err.
	 *
	 * @param result String
	 * @param err    Throwable
	 * @return String
	 */
	private String getResponsePayload(String result, Throwable err) {
		if (ObjectUtils.isNotEmpty(result)) {
			return result;
		} else if (ObjectUtils.isNotEmpty(err)) {
			return err.getMessage();
		} else {
			return null;
		}
	}
}