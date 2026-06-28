package com.spring.demo.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    @Before(
      "execution(* com.example.demo.service.*.*(..))")
    public void beforeMethod(
            JoinPoint joinPoint) {

        System.out.println(
          "AOP Advice Running Before Method");

        System.out.println(
          "Method Name : "
          + joinPoint.getSignature().getName());
    }
}