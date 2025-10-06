package com.shiv.testing.service;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Map;

@ExtendWith(MockitoExtension.class)
public class MockitoExampleTest {

    @Mock
    private List<Integer> list;

    @Mock
    private Map<String, Integer> map;


    @Test
    public void mockExampleTest(){

        int listSize=5;
        int valueAtZerothPosition=7;

        Mockito.when(list.size()).thenReturn(5);
        Mockito.when(map.get("zero")).thenReturn(7);

        int actualListSize=list.size();
        System.out.println("The Size of List is: "+actualListSize);

        Assertions.assertEquals(valueAtZerothPosition, map.get("zero"));
    }
}
