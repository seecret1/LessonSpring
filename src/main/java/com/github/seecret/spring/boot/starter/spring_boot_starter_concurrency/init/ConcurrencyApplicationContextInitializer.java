package com.github.seecret.spring.boot.starter.spring_boot_starter_concurrency.init;

import com.github.seecret.spring.boot.starter.spring_boot_starter_concurrency.bean.ThreadsInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationContextInitializer;
import org.springframework.context.ConfigurableApplicationContext;

public class ConcurrencyApplicationContextInitializer implements ApplicationContextInitializer<ConfigurableApplicationContext> {

    private static final Logger LOG = LoggerFactory.getLogger(ConcurrencyApplicationContextInitializer.class);

    @Override
    public void initialize(ConfigurableApplicationContext applicationContext) {
        LOG.info("Вызов ConcurrencyApplicationContextInitializer");

        applicationContext.getBeanFactory().registerSingleton("concurrencyApplicationContextInitializer", new ThreadsInfo());
    }
}
