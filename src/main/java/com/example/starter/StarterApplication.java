package com.example.starter;

import com.github.seecret.spring.boot.starter.spring_boot_starter_concurrency.bean.BarrierAction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.annotation.Bean;
import org.springframework.context.event.EventListener;

@SpringBootApplication
public class StarterApplication {

	@Bean
	public BarrierAction barrierAction() {
		return () -> System.out.println("Я вызываюсь из приложения");
	}

	@Autowired
	private ExampleBean exampleBean;

	public static void main(String[] args) {
		SpringApplication.run(StarterApplication.class, args);
	}

	@EventListener(ApplicationReadyEvent.class)
	public void onEvent() {
//		new Thread(() -> exampleBean.lockWith()).start();
//		new Thread(() -> exampleBean.lockWith()).start();
//		new Thread(() -> exampleBean.lockWith()).start();

//		new Thread(() -> exampleBean.barrier()).start();
//		new Thread(() -> exampleBean.barrier()).start();
//		new Thread(() -> exampleBean.barrier()).start();
//		new Thread(() -> exampleBean.barrier()).start();
//		new Thread(() -> exampleBean.barrier()).start();

		new Thread(() -> exampleBean.semaphore()).start();
		new Thread(() -> exampleBean.semaphore()).start();
		new Thread(() -> exampleBean.semaphore()).start();
		new Thread(() -> exampleBean.semaphore()).start();

	}

}
