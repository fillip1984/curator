package com.illizen.tutorial.curator.model;

import com.illizen.tutorial.curator.model.base.BaseEntity;

import jakarta.persistence.Entity;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
@Data
@EqualsAndHashCode(callSuper = true)
public class Application extends BaseEntity {

    private String name;
    private String description;
}
