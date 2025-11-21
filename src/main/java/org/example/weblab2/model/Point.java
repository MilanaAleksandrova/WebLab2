package org.example.weblab2.model;

import java.math.BigDecimal;

public class Point {
    public Point(BigDecimal x, BigDecimal y, BigDecimal r) {
        this.x = x;
        this.y = y;
        this.r = r;
        this.isHit = false;
    }

    public BigDecimal getX() {
        return x;
    }

    BigDecimal x;

    public void setHit(boolean hit) {
        isHit = hit;
    }

    BigDecimal y;

    public BigDecimal getR() {
        return r;
    }

    public BigDecimal getY() {
        return y;
    }

    BigDecimal r;
    boolean isHit;
}
