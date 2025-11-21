package org.example.weblab2.controller;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.weblab2.DTO.ResultDTO;
import org.example.weblab2.model.Point;
import org.example.weblab2.service.AreaCheckService;
import org.example.weblab2.validation.PointValidator;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;

@WebServlet(name="AreaCheckServlet", value="/check")
public class AreaCheckServlet extends HttpServlet {

    Gson gson = new GsonBuilder()
            .registerTypeAdapter(Duration.class, new TypeAdapter<Duration>() {
                @Override
                public void write(JsonWriter out, Duration value) throws IOException {
                    if (value == null) {
                        out.nullValue();
                    } else {
                        out.value(value.getSeconds());
                    }
                }

                @Override
                public Duration read(JsonReader in) throws IOException {
                    if (in.peek() == null) {
                        return null;
                    }
                    long seconds = in.nextLong();
                    return Duration.ofSeconds(seconds);
                }
            })
            .create();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        LocalDateTime time = LocalDateTime.now();
        try {
            Point point = new Point(
                    getBigDecimalParameter(request, "x"),
                    getBigDecimalParameter(request, "y"),
                    getBigDecimalParameter(request, "r")
            );
            PointValidator.validatePoint(point);

            boolean isHit = AreaCheckService.check(point.getX(), point.getY(), point.getR());
            point.setHit(isHit);

            Duration duration = Duration.between(time, LocalDateTime.now());

            ResultDTO resultDTO = new ResultDTO(point, duration);

            response.setHeader("Cache-Control", "no-cache");
            response.setContentType("application/json; charset=utf-8");
            response.getWriter().println(gson.toJson(resultDTO));

        } catch (IllegalArgumentException e){
            response.sendError(422, e.getMessage());
        }

    }

    private BigDecimal getBigDecimalParameter(HttpServletRequest request, String paramName){
        String strParam = request.getParameter(paramName);
        try {
            return new BigDecimal(strParam.trim().replace(",", "."));
        } catch (NumberFormatException e){
            throw new IllegalArgumentException("Invalid number format for " + paramName + ": " + strParam);
        }
    }


}