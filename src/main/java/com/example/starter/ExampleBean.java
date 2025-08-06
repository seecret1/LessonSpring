package com.example.starter;

import com.github.seecret.spring.boot.starter.spring_boot_starter_concurrency.annotation.Lockable;
import com.github.seecret.spring.boot.starter.spring_boot_starter_concurrency.annotation.UseCyclicBarrier;
import com.github.seecret.spring.boot.starter.spring_boot_starter_concurrency.annotation.UseSemaphore;
import com.github.seecret.spring.boot.starter.spring_boot_starter_concurrency.bean.BarrierAction;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class ExampleBean {

    @Lockable(resource = "lockWith")
    public void lockWith() {
        System.out.println("Я вызываюсь с метода lockWith");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    @UseCyclicBarrier(parties = 14, barrier = "barrier")
    public void barrier() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("barrier -> Я завершил работу: " + Thread.currentThread().threadId());
    }

    @UseSemaphore(target = "semaphore", permits = 1)
    public void semaphore() {
        System.out.println("semaphore -> Начниаю работу: " + Thread.currentThread().threadId());

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("semaphore -> Закончил работу: " + Thread.currentThread().threadId());
    }
}