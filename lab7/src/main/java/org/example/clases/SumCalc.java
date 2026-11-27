package org.example.clases;

public class SumCalc {
    public static double sum(Number... nums){
        double res = 0;
        for (Number num : nums) {
            res += num.doubleValue();
        }
        return res;
    }
}
