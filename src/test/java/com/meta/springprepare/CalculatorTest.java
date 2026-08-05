package com.meta.springprepare;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {
    @Test
    @DisplayName("더하기 테스트")
    void test() {
        Calculator calculator = new Calculator();  //계산기 인스턴스(객체) 생성
        Double result = calculator.operate(8, "+", 2);

        System.out.println("result = " + result);

        Assertions.assertEquals(10, result);
    }

    @Test
    @DisplayName("빼기 테스트")
    void test2(){
        Calculator calculator = new Calculator();
        Double result = calculator.operate(8, "-", 2);

        System.out.println("result = " + result);

        Assertions.assertEquals(6, result);
    }

    @Test
    @DisplayName("곱하기 테스트")
    void test3(){
        Calculator calculator = new Calculator();
        Double result = calculator.operate(8, "*", 2);

        System.out.println("result = " + result);

        Assertions.assertEquals(16, result);
    }

    @Test
    @DisplayName("나누기 테스트")
    void test4(){
        Calculator calculator = new Calculator();
        Double result = calculator.operate(8, "/", 2);

        System.out.println("result = " + result);

        Assertions.assertEquals(4, result);


    }

}