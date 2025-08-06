package com.github.seecret.spring.boot.starter.spring_boot_starter_concurrency.analyzer;

import com.github.seecret.spring.boot.starter.spring_boot_starter_concurrency.exception.ConcurrencyStartupException;
import org.springframework.boot.diagnostics.AbstractFailureAnalyzer;
import org.springframework.boot.diagnostics.FailureAnalysis;

public class ConcurrencyFailureAnalyzer extends AbstractFailureAnalyzer<ConcurrencyStartupException> {

    @Override
    protected FailureAnalysis analyze(Throwable rootFailure, ConcurrencyStartupException cause) {
        return new FailureAnalysis(cause.getMessage(), "Укажите вылидные значения для свойств", cause);
    }
}
