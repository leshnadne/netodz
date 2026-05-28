package ru.netology.service;
    
public class CustomsService{

    public static double calculateCustoms(int cost, int weight){

        final int WEIGHT_RATE = 100;

        double result = ((int)cost * 0.01) + weight * WEIGHT_RATE;
        return result;
    }
}

