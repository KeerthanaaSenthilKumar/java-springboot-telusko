package com.example.spring_boot_rest.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {

    private static final Logger LOGGER = LoggerFactory.getLogger(LoggingAspect.class);

    //return type, fully classified class name,method name, args
    // * for all method
    @Before("execution(* com.example.spring_boot_rest.service.JobService.getAllJobs(..))")
    public void logMethodCall(JoinPoint jp){
        LOGGER.info("Method Called " + jp.getSignature().getName() );
    }

    @After("execution(* com.example.spring_boot_rest.service.JobService.getAllJobs(..))")
    public void logMethodCalled(JoinPoint jp){
        LOGGER.info("Method executed " + jp.getSignature().getName() );
    }

    @AfterThrowing("execution(* com.example.spring_boot_rest.service.JobService.getJob(..))")
    public void logMethodCrash(JoinPoint jp){
        LOGGER.info("Method has some issue " + jp.getSignature().getName() );
    }

    @AfterReturning("execution(* com.example.spring_boot_rest.service.JobService.getJob(..))")
    public void logMethodExecutedSuccessfully(JoinPoint jp){
        LOGGER.info("Method executed successfully  " + jp.getSignature().getName() );
    }
}
