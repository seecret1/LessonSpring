package com.github.seecret.spring.boot.starter.spring_boot_starter_concurrency.aspect;

import com.github.seecret.spring.boot.starter.spring_boot_starter_concurrency.annotation.UseSemaphore;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Semaphore;

@Aspect
public class UseSemaphoreAspect {

    private static final Logger LOG = LoggerFactory.getLogger(UseSemaphoreAspect.class);

    private final Map<String, Semaphore> semaphores = new ConcurrentHashMap<>();

    @Pointcut("@annotation(useSemaphore)")
    public void useSemaphorePointcut(UseSemaphore useSemaphore) {}

    @Around("useSemaphorePointcut(useSemaphore)")
    public Object useSemaphoreAround(ProceedingJoinPoint joinPoint, UseSemaphore useSemaphore) throws Throwable {
        Semaphore semaphore = semaphores.computeIfAbsent(useSemaphore.target(),
                k -> new Semaphore(useSemaphore.permits()));

        try {
            semaphore.acquire();
            LOG.info("Семафор захвачем потоком: " + Thread.currentThread().threadId());

            return joinPoint.proceed();
        }
        finally {
            semaphore.release();

            LOG.info("Семафор отпущен потоком: " + Thread.currentThread().threadId());
        }
    }
}
