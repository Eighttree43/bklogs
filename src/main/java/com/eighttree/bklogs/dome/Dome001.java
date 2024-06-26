package com.eighttree.bklogs.dome;


import java.math.BigDecimal;

/**
 * Dome001
 *
 * @author zhangzihang
 * @since 2023-08-30 17:06
 */
public class Dome001 {

    public static void main(String[] args) throws Exception {
        System.out.println(getResult(new BigDecimal("7848.52")));
        System.out.println((0.9 * 0.01 * 100 + 0.375 * 0.01 * 900 + 0.12 * 0.01 * 4000 + 0.075 * 0.01 * 2848.52) * 0.80);
    }


    public static BigDecimal getResult(BigDecimal z) {
        BigDecimal result = new BigDecimal(0);
        if (z.compareTo(BigDecimal.valueOf(100)) > 0) {
            result = result.add(BigDecimal.valueOf(100 * 0.9 * 0.01));
            z = z.subtract(new BigDecimal(100));
        } else {
            result = result.add(z.multiply(BigDecimal.valueOf(0.9 * 0.01)));
            return result.multiply(BigDecimal.valueOf(0.8));
        }
        if (z.compareTo(BigDecimal.valueOf(1000)) > 0) {
            result = result.add(BigDecimal.valueOf(900 * 0.375 * 0.01));
            z = z.subtract(new BigDecimal(900));
        } else {
            result = result.add(z.multiply(BigDecimal.valueOf(0.375 * 0.01)));
            return result.multiply(BigDecimal.valueOf(0.8));
        }
        if (z.compareTo(BigDecimal.valueOf(5000)) > 0) {
            result = result.add(BigDecimal.valueOf(4000 * 0.12 * 0.01));
            z = z.subtract(new BigDecimal(4000));
        } else {
            result = result.add(z.multiply(BigDecimal.valueOf(0.375 * 0.01)));
            return result.multiply(BigDecimal.valueOf(0.8));
        }
        if (z.compareTo(BigDecimal.valueOf(10000)) > 0) {
            result = result.add(BigDecimal.valueOf(5000 * 0.075 * 0.01));
            z = z.subtract(new BigDecimal(5000));
        } else {
            result = result.add(z.multiply(BigDecimal.valueOf(0.075 * 0.01)));
            return result.multiply(BigDecimal.valueOf(0.8));
        }
        if (z.compareTo(BigDecimal.valueOf(100000)) > 0) {
            result = result.add(BigDecimal.valueOf(90000 * 0.015 * 0.01));
            z = z.subtract(new BigDecimal(90000));
        } else {
            result = result.add(z.multiply(BigDecimal.valueOf(0.015 * 0.01)));
            return result.multiply(BigDecimal.valueOf(0.8));
        }
        return result.add(z.multiply(BigDecimal.valueOf(0.01 * 0.01))).multiply(BigDecimal.valueOf(0.8));
    }
}
