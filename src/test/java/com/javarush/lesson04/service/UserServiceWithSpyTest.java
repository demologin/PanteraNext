package com.javarush.lesson04.service;

import com.javarush.lesson04.entity.User;
import com.javarush.lesson04.repository.Dao;
import com.javarush.lesson04.repository.Id;
import com.javarush.lesson04.repository.UserMemoryRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class UserServiceWithSpyTest {

    @Spy
    private Dao<User> dao = new UserMemoryRepository();
    private UserService userService;
    private MockedStatic<Id> idMockedStatic;

    @BeforeEach
    void setUp() {
        idMockedStatic = mockStatic(Id.class);
        idMockedStatic.when(Id::newId).thenReturn(1L, 2L, 3L,4L);
        userService = new UserService(dao);
        User ivanov= new User(null, "Ivanov", "qwerty");
        User sidorov= new User(null, "Sidorov", "123456");
        userService.create(ivanov);
        userService.create(sidorov);
    }

    @AfterEach
    void tearDown() {
        idMockedStatic.close();
    }

    @Test
    void create() {
        User user = new User(null, "Petrov", "asdfgh");
        User newUser = userService.create(user);
        Long id = newUser.getId();
        User userInDb = userService.get(id);
        assertEquals(3, id);
        assertEquals("Petrov", userInDb.getName());
        verify(dao).get(Mockito.anyLong());
        verify(dao,Mockito.atLeastOnce()).create(Mockito.any());
    }

    @Test
    void getAll() {
        List<User> all = userService.getAll();
        assertEquals(2, all.size());
    }

    @Test
    void get() {
        User user = userService.get(1L);
        assertEquals("Ivanov", user.getName());
    }

    @Test
    void update() {
        User user = userService.get(1L);
        user.setName("Joe");
        userService.update(user);
        User userInDb= userService.get(1L);
        assertEquals("Joe", userInDb.getName());
    }

    @Test
    void deleteById() {
        userService.deleteById(1L);
        List<User> all = userService.getAll();
        assertEquals(1, all.size());
        userService.deleteById(2L);
        all = userService.getAll();
        assertEquals(0, all.size());
    }
}