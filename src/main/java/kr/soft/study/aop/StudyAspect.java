package kr.soft.study.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;
@Slf4j
@Aspect
@Component
public class StudyAspect {

    // execution (접근제어자 패키지 , 클래스명 ,메소드명 (매게변수 타입)..
    @Before("execution(* kr.soft.study.api.StudyController.*(..))")
    static void beforeApi(JoinPoint joinPoint) {
        log.info("=========================== ✅BEFORE =====================");

    }

    @AfterReturning("execution(* kr.soft.study.api.StudyController.*(..))")
    static void afterReturningApi(JoinPoint joinPoint) {
        log.info("=========================== ✅AFTER - RETURNING =====================");
        log.info("type-name : {}",joinPoint.getSignature().getDeclaringTypeName());
        log.info("getName : {}",joinPoint.getSignature().getName());
    }
    @AfterThrowing(value = "execution(* kr.soft.study.api.StudyController.*(..))",
    throwing = "exception")
    static void afterThrowingApi(JoinPoint joinPoint ,  Exception exception) {
        log.info("===========================  AFTER - THROWING =====================");
        log.info("type-name : {}",joinPoint.getSignature().getDeclaringTypeName());
        log.info("getName : {}",joinPoint.getSignature().getName());
    }
    @Around("execution(* kr.soft.study.api.StudyController.*(..))")
    static Object afterAroundApi(ProceedingJoinPoint joinPoint) throws Throwable {
        log.info("=========================== AROUND START =====================");
        log.info("type-name : {}",joinPoint.getSignature().getDeclaringTypeName());
        log.info("getName : {}",joinPoint.getSignature().getName());
       long start =  System.currentTimeMillis(); //1초

        //년,월,일,시,분 이 모든것을 초로 환산 , 21억 이상이므로 LONGㅇ로 ..

        //프로젝트
        Object result = joinPoint.proceed();
        long end = System.currentTimeMillis();
        log.info("============================Around END =====================");
        log.info("type-name : {}",joinPoint.getSignature().getDeclaringTypeName());
        log.info("getName : {}",joinPoint.getSignature().getName());
        log.info("실행시간: {}",end-start);

        return result;
    }

}
