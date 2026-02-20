package com.spring.jila.domain.infrastructure.stream;

import com.spring.jila.dtos.responses.RideRequestResponse;
import com.spring.jila.models.ride.ERideRequestStatus;
import com.spring.jila.repositories.RideRequestRepository;
import com.spring.jila.utilities.helpers.RideRequestHelper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Component
public class RideRequestEventStream {

    private static final Logger logger = LoggerFactory.getLogger(RideRequestEventStream.class);

    private final List<SseEmitter> emitters = new CopyOnWriteArrayList<>();
    private final RideRequestRepository rideRequestRepository;
    private final RideRequestHelper rideRequestHelper;

    public RideRequestEventStream(RideRequestRepository rideRequestRepository, RideRequestHelper rideRequestHelper) {
        this.rideRequestRepository = rideRequestRepository;
        this.rideRequestHelper = rideRequestHelper;
    }

    public SseEmitter subscribe() {
        SseEmitter emitter = new SseEmitter(60_000L);

        this.emitters.add(emitter);

        try {
            List<RideRequestResponse> rideRequests =
                    rideRequestRepository.findAll().stream()
                            .filter(r -> r.getRideRequestStatus().getRideRequestStatus() == ERideRequestStatus.AVAILABLE)
                            .map(rideRequestHelper::toResponse)
                            .toList();
            emitter.send(SseEmitter.event()
                    .name("connected")
                    .data("Connected to Ride Stream"));
            emitter.send(SseEmitter.event()
                    .name("ride-requests-batch")
                    .data(rideRequests));
        } catch (IOException e) {
            emitter.completeWithError(e);
        }

        emitter.onCompletion(() -> emitters.remove(emitter));
        emitter.onTimeout(() -> {
            logger.debug("Emitter timeout");
            emitters.remove(emitter);
        });
        emitter.onError((e) -> {
            logger.debug("Emitter error: {}", e.getMessage());
            emitters.remove(emitter);
        });

        return emitter;
    }

    public void publishRequests(List<RideRequestResponse> responses) {
        publishEvent("ride-requests-batch", responses);
    }

    private void publishEvent(String eventName, Object data) {
        for (SseEmitter emitter : new CopyOnWriteArrayList<>(emitters)) {
            try {
                emitter.send(SseEmitter.event()
                        .name(eventName)
                        .data(data));
            } catch (Exception e) {
                emitters.remove(emitter);
            }
        }
    }

    public int getConnectedEmitterCount() {
        return emitters.size();
    }

    @Scheduled(fixedRate = 20000) // Every 20 seconds
    public void sendHeartbeat() {
        if (emitters.isEmpty()) return;

        for (SseEmitter emitter : emitters) {
            try {
                emitter.send(SseEmitter.event().comment("heartbeat"));
            } catch (Exception e) {
                emitters.remove(emitter);
            }
        }
    }
}