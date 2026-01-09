package com.meta.springprepare.calculator;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {
    void test(){
        // Given/When/Then 패턴으로 작성해야 좋다.
        // Given
        Double num1 = 8.0;
        String op = "+";
        Double num2 = 2.0;
        Calculator calculator = new Calculator(); //해당 클래스 타입의 변수 명을 인스턴스화 new Cacluator로 생성자 호출

        //When
        Double result = calculator.operate(8,"+", 2);
        System.out.println("result = " + result);

        //Then
        Assertions.assertEquals(10, result);
    }
    @Test
    @DisplayName("나누기 테스트")
    void test1(){
        // Given/When/Then 패턴으로 작성해야 좋다.
        // Given
        Double num1 = 8.0;
        String op = "/";
        Double num2 = 2.0;
        Calculator calculator = new Calculator(); //해당 클래스 타입의 변수 명을 인스턴스화 new Cacluator로 생성자 호출

        //When
        Double result = calculator.operate(8,"/", 2);
        System.out.println("result = " + result);

        //Then
        Assertions.assertEquals(4, result);
    }
}