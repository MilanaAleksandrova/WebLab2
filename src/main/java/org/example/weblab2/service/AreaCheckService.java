package org.example.weblab2.service;

import java.math.BigDecimal;

public class AreaCheckService {
    public static boolean check(BigDecimal x, BigDecimal y, BigDecimal r) {
        BigDecimal zero = BigDecimal.ZERO;

        if (x.compareTo(zero) >= 0 && y.compareTo(zero) >= 0) {
            return x.compareTo(r) <= 0 && y.compareTo(r) <= 0;
        }

        if (x.compareTo(zero) <= 0 && y.compareTo(zero) <= 0) {
            BigDecimal x2 = x.multiply(x);
            BigDecimal y2 = y.multiply(y);
            BigDecimal r2 = r.multiply(r);
            return x2.add(y2).compareTo(r2) <= 0;
        }

        if (x.compareTo(zero) <= 0 && y.compareTo(zero) >= 0) {
            BigDecimal twoX = x.multiply(BigDecimal.valueOf(2));
            BigDecimal expr = twoX.add(r);
            return y.compareTo(expr) <= 0;
        }

        return false;
    }
}
