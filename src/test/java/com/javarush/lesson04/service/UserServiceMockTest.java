package com.javarush.lesson04.service;

import com.javarush.lesson04.entity.User;
import com.javarush.lesson04.repository.Dao;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceMockTest {

    public static final long ID = 123L;
    @Mock
    private Dao<User> daoMock;

    private UserService userService;

    private User ivanov;
    private User sidorov;

    @BeforeEach
    void setUp() {
        userService = new UserService(daoMock);
        ivanov = new User(null, "Ivanov", "qwerty");
        sidorov = new User(null, "Sidorov", "123456");
    }

    @AfterEach
    void tearDown() {
    }

    @Test
    void create() {
        //given
        User result = new User(ID, ivanov.getName(), ivanov.getPassword());
        when(daoMock.create(ivanov))
                .thenReturn(Optional.of(result));
        doReturn(Optional.of(result))
                .when(daoMock).get(ID);
        //when
        User newUser = userService.create(ivanov);
        Long id = newUser.getId();
        User userInDb = userService.get(id);
        //then
        assertEquals(ID, id);
        assertEquals(ivanov.getName(), userInDb.getName());
        verify(daoMock, Mockito.times(1))
                .create(Mockito.any(User.class));
        verify(daoMock)
                .get(ID);
    }

    @Test
    void getAll() {
        //given
        when(daoMock.getAll())
                .thenReturn(Stream.of(ivanov, sidorov));
        //when
        List<User> all = userService.getAll();
        //then
        assertEquals(2, all.size());

    }

    @Test
    void get() {
        //given
        User result = new User(ID, ivanov.getName(), ivanov.getPassword());
        doReturn(Optional.of(result))
                .when(daoMock).get(ID);
        //when
        User user = userService.get(ID);
        //then
        assertEquals("Ivanov", user.getName());
        verify(daoMock).get(Mockito.anyLong());
    }

    @Test
    void update() {
        //given
        User result = new User(124L, "Joe", ivanov.getPassword());
        doReturn(Optional.of(ivanov))
                .when(daoMock).get(ID);
        when(daoMock.update(ivanov))
                .thenReturn(Optional.of(result));
        //when
        User user = userService.get(ID);
        user.setName("Joe");
        User userInDb = userService.update(user);
        //then
        assertEquals("Joe", userInDb.getName());
        verify(daoMock)
                .update(Mockito.any(User.class));
        verify(daoMock)
                .get(Mockito.anyLong());
    }

    @Test
    void deleteById() {
        //given
        doReturn(Boolean.TRUE)
                .when(daoMock)
                .deleteById(ID);
        when(daoMock.getAll())
                .thenReturn(Stream.of(sidorov,sidorov,sidorov));
        //when
        userService
                .deleteById(ID);
        List<User> all = userService.getAll();
        //then
        assertEquals(3, all.size());
        verify(daoMock)
                .deleteById(ID);
    }
}