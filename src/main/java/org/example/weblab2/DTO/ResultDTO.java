package org.example.weblab2.DTO;

import org.example.weblab2.model.Point;

import java.time.Duration;

public class ResultDTO {
    Point point;
    Duration duration;

    public ResultDTO(Point point, Duration duration) {
        this.point = point;
        this.duration = duration;
    }
}
