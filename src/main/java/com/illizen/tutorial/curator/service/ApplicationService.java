package com.illizen.tutorial.curator.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.illizen.tutorial.curator.model.Application;
import com.illizen.tutorial.curator.repository.ApplicationRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

@Service
@RequiredArgsConstructor
@Log4j2
public class ApplicationService {
    private final ApplicationRepository applicationRepository;

    public Application create(Application application) {
        log.info("Creating application: {}", application);
        return applicationRepository.save(application);
    }

    public List<Application> read() {
        log.info("Reading all applications");
        return applicationRepository.findAll();
    }

    public Application read(Long id) {
        log.info("Reading application with id: {}", id);
        return applicationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Application not found for id: " + id));
    }

    public Application update(Application application) {
        log.info("Updating application: {}", application);
        return applicationRepository.save(application);
    }

    public boolean delete(Long id) {
        log.info("Deleting application with id: {}", id);
        applicationRepository.deleteById(id);
        return true;
    }
}
