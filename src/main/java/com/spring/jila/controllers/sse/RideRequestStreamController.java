// Test SSE endpoint with proper logging
package com.spring.jila.controllers.sse;

import com.spring.jila.domain.infrastructure.stream.RideRequestEventStream;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import jakarta.servlet.http.HttpServletResponse;

/**
 * REST controller for Server-Sent Events (SSE) streaming of ride requests.
 *
 * Enhanced with detailed logging to diagnose header issues.
 */
@RestController
@RequestMapping("/api/ride-requests")
@RequiredArgsConstructor
public class RideRequestStreamController {

    private static final Logger logger = LoggerFactory.getLogger(RideRequestStreamController.class);

    private final RideRequestEventStream rideRequestEventStream;

    /**
     * Subscribe to the ride request stream.
     *
     * This endpoint keeps the HTTP connection open and sends events to the client
     * as Server-Sent Events (SSE).
     */
    @GetMapping(value = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter streamRideRequests(HttpServletResponse response) {
        logger.info("Driver connected to ride request stream");

        // Explicitly set headers to ensure they're sent to browser
        response.setHeader("Content-Type", "text/event-stream;charset=UTF-8");
        response.setHeader("Cache-Control", "no-cache");
        response.setHeader("Connection", "keep-alive");
        response.setHeader("X-Accel-Buffering", "no");  // Disable Nginx buffering
        response.setHeader("Access-Control-Allow-Origin", "*");  // CORS

        logger.debug("Response headers set:");
        logger.debug("  Content-Type: text/event-stream;charset=UTF-8");
        logger.debug("  Cache-Control: no-cache");
        logger.debug("  Connection: keep-alive");
        logger.debug("  X-Accel-Buffering: no");
        logger.debug("  Access-Control-Allow-Origin: *");

        SseEmitter emitter = rideRequestEventStream.subscribe();

        logger.debug("SseEmitter returned to browser");
        return emitter;
    }
}