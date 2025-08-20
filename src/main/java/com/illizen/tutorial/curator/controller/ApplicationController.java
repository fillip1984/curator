package com.illizen.tutorial.curator.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.illizen.tutorial.curator.model.Application;
import com.illizen.tutorial.curator.service.ApplicationService;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

@RestController
@RequestMapping("/api/v1/applications")
@RequiredArgsConstructor
@Log4j2
public class ApplicationController {

    private final ApplicationService applicationService;

    @PostMapping
    public Application create(@RequestBody Application application) {
        return applicationService.create(application);
    }

    @GetMapping
    public List<Application> read() {
        return applicationService.read();
    }

    @GetMapping("/{id}")
    public Application getApplicationById(@PathVariable Long id) {
        return applicationService.read(id);
    }

    @PutMapping("/{id}")
    public Application updateApplication(@PathVariable Long id, @RequestBody Application application) {
        application.setId(id);
        return applicationService.update(application);
    }

    @DeleteMapping("/{id}")
    public void deleteApplication(@PathVariable Long id) {
        applicationService.delete(id);
    }

}
