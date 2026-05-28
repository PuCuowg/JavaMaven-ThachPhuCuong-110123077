package com.example;

public class GiaiPhuongTrinhBac1 {

    public static String giai(double a, double b) {

        if (a == 0 && b == 0) {
            return "Vo so nghiem";
        }

        if (a == 0 && b != 0) {
            return "Vo nghiem";
        }

        double x = -b / a;

        return "x = " + x;
    }
}