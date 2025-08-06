package com.github.seecret.spring.boot.starter.spring_boot_starter_concurrency.bean;

public class BarrierActionImpl implements BarrierAction {
    @Override
    public void action() {
        System.out.println("Барьер сработал");
    }
}
