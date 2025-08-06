package com.github.seecret.spring.boot.starter.spring_boot_starter_concurrency.exception;

public class ConcurrencyStartupException extends RuntimeException {

    public ConcurrencyStartupException() {

    }

    public ConcurrencyStartupException(String message) {
        super(message);
    }
}
