package com.meta.springprepare.entity;

import lombok.Getter;

@Getter
public class Star {
    String name;
    int age;

    public Star(String name, int age) {
        this.name = name;
        this.age = age;
    }

//    public Star() {} // 기본 생성자
}
