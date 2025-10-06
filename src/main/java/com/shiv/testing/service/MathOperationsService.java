package com.shiv.testing.service;

public class MathOperationsService {

    public static int addition(int a, int b){
        return a+b;
    }

    public static int subtraction(int a, int b){
        return a-b;
    }

    public static int multiplication(int a, int b){
        return a*b;
    }

    public static int division(int a, int b){
        return a/b;
    }

    public static int addAnyNumbers(int ...numbers){
        int sum=0;

        for(int n: numbers){
            sum+=n;
        }

        return sum;
    }
}
