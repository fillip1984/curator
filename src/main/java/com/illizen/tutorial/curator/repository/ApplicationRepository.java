package com.illizen.tutorial.curator.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.illizen.tutorial.curator.model.Application;

public interface ApplicationRepository extends JpaRepository<Application, Long> {

}
