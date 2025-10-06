package com.shiv.testing.service;


import org.junit.jupiter.api.*;

import java.time.LocalDateTime;

public class MathOperationServiceJUnit5Test {

    @BeforeAll
    public static void init(){
        System.out.println("BeforeAll annotation");
        System.out.println("Start at time: "+ LocalDateTime.now());
    }


    @AfterAll
    public static void cleanup(){
        System.out.println("AfterAll annotation");
        System.out.println("End at time: "+LocalDateTime.now());
    }

    @BeforeEach
    public void beforeEachTest(){
        System.out.println("Before Each Test");
    }

    @AfterEach
    public void afterEachTest(){
        System.out.println("After Each Test");
    }

    @Test
    public void additionTest(){

        int actualResult = MathOperationsService.addition(12, 10);
        int expectedResult=22;

        Assertions.assertEquals(expectedResult, actualResult, "Test fail");

    }

    @Disabled
    @Test
    public void addAnyNumberTest(){
        int actualResult = MathOperationsService.addAnyNumbers(2, 4, 5, 12);
        int expectedResult=23;

        Assertions.assertEquals(expectedResult, actualResult, "Test Fail");
    }
}
