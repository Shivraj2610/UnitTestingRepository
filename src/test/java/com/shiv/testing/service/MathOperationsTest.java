
/*
       1. @Test
       2. @BeforeClass
       3. @AfterClass
       4. @Before -> It execute before each test case/ or test method
       5. @After -> It execute after each test case/ or test method
 */


//package com.shiv.testing.service;
//
//import org.junit.*;
//
//import java.time.LocalDate;
//
//
//public class MathOperationsTest {
//
//    @BeforeClass
//    public static void init(){
//        System.out.println("Before All Test Cases");
//        System.out.println("Start time: "+ LocalDate.now());
//    }
//
//    @Before
//    public void beforeEachTestCase(){
//        System.out.println("Before TEST CASE");
//    }
//
//    @After
//    public void afterEachTestCase(){
//        System.out.println("AFTER TEST CASE");
//    }
//
//    @Test(timeout = 1000)
//    public void additionTest() throws InterruptedException {
//
//        System.out.println("Test for Addition");
//
////        Thread.sleep(2000);
//
//        int result=MathOperations.addition(10, 21);
//        int expectedResult=31;
//
//        Assert.assertEquals(expectedResult, result);
//    }
//
//    @Test
//    public void addAnyNumber(){
//
//        System.out.println("Test for Addition Any Number");
//
//        int result=MathOperations.addAnyNumbers(1,4,5,20);
//        int expectedResult=30;
//
//        Assert.assertEquals(expectedResult, result);
//    }
//
//
//    @AfterClass
//    public static void cleanup(){
//        System.out.println("After all test cases");
//        System.out.println("End Time: "+LocalDate.now());
//    }
//}
