package com.alaa.parfum;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import com.alaa.entities.Parfum;
import com.alaa.repos.ParfumRepository;

@SpringBootApplication
@EntityScan("com.alaa.entities")           
@EnableJpaRepositories("com.alaa.repos")   
public class ParfumApplication implements CommandLineRunner {
    @Autowired
     ParfumRepository parfumRepository;
    public static void main(String[] args) {
        SpringApplication.run(ParfumApplication.class, args);
    }
    @Override
    public void run(String... args) throws Exception {      
        Parfum p1 = new Parfum("dior", 156.0, new Date());
        Parfum p2 = new Parfum("chanel", 156.0, new Date());
        parfumRepository.save(p1);
        parfumRepository.save(p2);

}
}