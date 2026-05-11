package com.example;

import java.util.List;

public class Solution {
    public static void task01() {

        Client client = new Client();
        List<Vitamin> vitamsList = client.getVitams();

        int n = vitamsList.size();
        Vitamin maxvit = vitamsList.get(0);
        for (int i = 1; i < n; i++) {
            if (vitamsList.get(i).getPrice() > maxvit.getPrice()) {
                maxvit = vitamsList.get(i);
            }
        }
        System.out.printf( "%s %f\n", maxvit.getName(), maxvit.getPrice());
    }
}
