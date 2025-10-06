package com.shiv.testing.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

public class AssertExampleTest {


    @Test
    public void coreUnderstanding(){
        String actualResult=new String("Shiv");
        String expectedResult=new String("Shiv");

        //assertSame check the Object is Same or not if both are pointing to same object then pass else fail
//        Assertions.assertSame(expectedResult, actualResult);


        //assertEquals check the content
        Assertions.assertEquals(expectedResult, actualResult);
    }


    @Test
    public void checkForArray(){
        int[] actualResult={1,2,3,4};
        int[] expectedResult={1,2,3,4};

        Assertions.assertArrayEquals(expectedResult, actualResult);
    }


    @Test
    public void checkForCollection(){
        List<Integer> actualResult= Arrays.asList(1,2,3,4);
        List<Integer> expectedResult=Arrays.asList(1,2,3,4);

        Assertions.assertIterableEquals(expectedResult, actualResult);
    }
}
