package org.example.ex_04.aspect;

import org.aspectj.lang.*;
import org.aspectj.lang.annotation.*;

import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    @Before(
            "execution(* org.example.ex_04.controller.*.*(..))"
    )
    public void before(
            JoinPoint joinPoint
    ){

        System.out.println(
                "Method: "
                        +joinPoint.getSignature().getName()
        );

        System.out.println(
                "Args: "
                        + Arrays.toString(
                        joinPoint.getArgs()
                )
        );
    }


    @AfterThrowing(
            value=
                    "execution(* org.example.ex_04.service.*.*(..))",

            throwing="e"
    )
    public void afterThrowing(
            Exception e
    ){

        System.out.println(
                "Exception: "
                        +e.getMessage()
        );
    }


    @Around(
            "execution(* org.example.ex04.controller.*.*(..))"
    )
    public Object measure(
            ProceedingJoinPoint point
    ) throws Throwable{

        long start=
                System.currentTimeMillis();

        Object result=
                point.proceed();

        long end=
                System.currentTimeMillis();

        System.out.println(
                point.getSignature()
                        .getName()
                        +" executed in "
                        +(end-start)
                        +" ms"
        );

        return result;
    }

}