package com.pruebas.app.model;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

@Tag("unit")
class UserTest {

    @Test
    void testUserConstructorAndGetters() {
        String name = "Alex Smith";
        User user = new User(name);

        assertThat(user.getId()).isNull();
        assertThat(user.getName()).isEqualTo(name);
        assertThat(user.toString()).contains("Alex Smith");
    }

    @Test
    void testNoArgsConstructor() {
        User user = new User();
        assertThat(user).isNotNull();
        assertThat(user.getName()).isNull();
    }

    @Test
    void testSetters() {
        User user = new User("Initial Name");
        Long newId = 5L;
        String newName = "Updated Name";

        user.setId(newId);
        user.setName(newName);

        assertThat(user.getId()).isEqualTo(newId);
        assertThat(user.getName()).isEqualTo(newName);
    }

    @Test
    void testEqualsAndHashCode_SameId() {
        User userA = new User("User A");
        userA.setId(10L);

        User userB = new User("User B");
        userB.setId(10L);

        assertThat(userA).isEqualTo(userB);
        assertThat(userA.hashCode()).isEqualTo(userB.hashCode());
    }

    @Test
    void testEqualsAndHashCode_DifferentId() {
        User userA = new User("User A");
        userA.setId(10L);

        User userC = new User("User A");
        userC.setId(20L);
        assertThat(userA).isNotEqualTo(userC);
        assertThat(userA.hashCode()).isNotEqualTo(userC.hashCode());
    }

    @Test
    void testEquals_NullAndDifferentClass() {
        User userA = new User("Test");
        userA.setId(1L);

        assertThat(userA).isNotEqualTo(null);
        assertThat(userA).isNotEqualTo(new Object());
    }
}