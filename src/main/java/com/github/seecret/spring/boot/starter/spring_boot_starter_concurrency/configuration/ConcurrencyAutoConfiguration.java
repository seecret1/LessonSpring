package com.github.seecret.spring.boot.starter.spring_boot_starter_concurrency.configuration;

import com.github.seecret.spring.boot.starter.spring_boot_starter_concurrency.aspect.LockAspect;
import com.github.seecret.spring.boot.starter.spring_boot_starter_concurrency.aspect.UseCyclicBarrierAspect;
import com.github.seecret.spring.boot.starter.spring_boot_starter_concurrency.aspect.UseSemaphoreAspect;
import com.github.seecret.spring.boot.starter.spring_boot_starter_concurrency.bean.BarrierAction;
import com.github.seecret.spring.boot.starter.spring_boot_starter_concurrency.bean.BarrierActionImpl;
import com.github.seecret.spring.boot.starter.spring_boot_starter_concurrency.configuration.properties.ConcurrencyProperties;
import com.github.seecret.spring.boot.starter.spring_boot_starter_concurrency.filter.ConditionalOnCyclicBarrierCondition;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnExpression;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

@AutoConfiguration
@EnableConfigurationProperties(ConcurrencyProperties.class)
public class ConcurrencyAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public BarrierAction barrierAction() {
        return new BarrierActionImpl();
    }

    @Bean
    @ConditionalOnExpression("${concurrentcy.lock-enbled:false}")
    public LockAspect lockAspect() {
        return new LockAspect();
    }

    @Bean
    @ConditionalOnCyclicBarrierCondition
    public UseCyclicBarrierAspect useCyclicBarrier(BarrierAction barrierAction) {
        return new UseCyclicBarrierAspect(barrierAction);
    }

    @Bean
    @ConditionalOnProperty(prefix = "concurrency", value = "semaphore-enabled",
            havingValue = "true", matchIfMissing = true)
    public UseSemaphoreAspect useSemaphoreAspect() {
        return new UseSemaphoreAspect();
    }
}
