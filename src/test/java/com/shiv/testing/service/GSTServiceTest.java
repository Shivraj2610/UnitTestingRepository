package com.shiv.testing.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;


@ExtendWith(MockitoExtension.class)
public class GSTServiceTest {


    @Mock
    private GSTProvider mockProvider;

    @InjectMocks
    private GSTService gstService;


    //Used to initialize Mockito
//    @BeforeEach
//    public void init(){
//        MockitoAnnotations.initMocks(this);
//    }

    @Test
    public void gstCalculateTest(){

        //To Create Mock Object
//        GSTProvider mockProvider = Mockito.mock(GSTProvider.class);
//
//        GSTService gstService=new GSTService(mockProvider);

        //Get the Data from the mock object's method
        Mockito.when(mockProvider.getGSTDetails()).thenReturn(18);

        int actualResult = gstService.calculateGST();

        Assertions.assertEquals(18, actualResult);
    }
}
