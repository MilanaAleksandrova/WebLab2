package org.example.weblab2.validation;

import org.example.weblab2.model.Point;

import java.math.BigDecimal;

public class PointValidator {

    public static void validatePoint(Point point) {
        validatePointField("X", point.getX(), -5, 5);
        validatePointField("Y", point.getY(), -3, 5);
        validatePointField("R", point.getR(), 1, 3);
    }

    private static void validatePointField(String fieldName, BigDecimal val, int min, int max) throws IllegalArgumentException {
        if (val != null) {
            BigDecimal minBD = BigDecimal.valueOf(min);
            BigDecimal maxBD = BigDecimal.valueOf(max);
            if (val.compareTo(minBD) < 0 || val.compareTo(maxBD) > 0) {
                throw new IllegalArgumentException("Value" + fieldName + " of point must be between " + min + " and " + max);
            }
        } else throw new IllegalArgumentException("Value " + fieldName + " of point is null");
    }
}
