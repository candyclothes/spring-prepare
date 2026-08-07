package com.meta.springprepare;

import com.meta.springprepare.entity.Star;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.ObjectMapper;

public class JacksonTest {

    @Test
    @DisplayName("Object to JSON")
    void test1() {
        Star star = new Star("meta", 30);

        ObjectMapper objectMapper = new ObjectMapper(); //Jackson 라이브러리의 변환을 수행하는 객체
        String json = objectMapper.writeValueAsString(star);

        System.out.println(json);

    }

    @Test
    @DisplayName("JSON to Object")
    void test2() {
        String json = "{\"name\":\"Meta\",\"age\":95}";

        ObjectMapper objectMapper = new ObjectMapper();
        Star Star = objectMapper.readValue(json, Star.class);

        System.out.println(Star.getName());
    }
}
