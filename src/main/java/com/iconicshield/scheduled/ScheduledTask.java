package com.iconicshield.scheduled;

import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Slf4j
@Component
public class ScheduledTask {

    @Scheduled(fixedRate = 10000)
    public void reportTime(){
        log.info("La fecha y hora actual es {}", LocalDateTime.now());
    }
}
