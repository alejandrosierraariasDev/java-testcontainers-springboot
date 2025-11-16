package com.pruebas.app.integration;



import com.pruebas.app.model.User;

import com.pruebas.app.repository.UserRepository;

import org.junit.jupiter.api.AfterEach;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.test.context.DynamicPropertyRegistry;

import org.springframework.test.context.DynamicPropertySource;

import org.testcontainers.containers.PostgreSQLContainer;

import org.testcontainers.junit.jupiter.Container;

import org.testcontainers.junit.jupiter.Testcontainers;



import java.util.List;



import static org.assertj.core.api.Assertions.assertThat;



@Testcontainers

@SpringBootTest

public class UserRepositoryIntegrationTest {



    @Container

    public static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:15.4")

            .withDatabaseName("testdb")

            .withUsername("test")

            .withPassword("test");



    @Autowired

    private UserRepository userRepository;



    @DynamicPropertySource

    static void properties(DynamicPropertyRegistry registry) {

        registry.add("spring.datasource.url", postgres::getJdbcUrl);

        registry.add("spring.datasource.username", postgres::getUsername);

        registry.add("spring.datasource.password", postgres::getPassword);

        registry.add("spring.datasource.driver-class-name", postgres::getDriverClassName);

        registry.add("spring.jpa.hibernate.ddl-auto", () -> "create-drop");

    }



    @AfterEach

    void teardown() {

        userRepository.deleteAll();

    }



    @Test

    void whenSaveUser_thenFindAllReturnsIt() {

        User u = new User("Alejandro Test");

        userRepository.save(u);



        List<User> users = userRepository.findAll();



        assertThat(users).hasSize(1);

        assertThat(users.get(0).getName()).isEqualTo("Alejandro Test");

    }

}