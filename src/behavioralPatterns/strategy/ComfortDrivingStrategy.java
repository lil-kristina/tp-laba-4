package behavioralPatterns.strategy;

public class ComfortDrivingStrategy implements DrivingStrategy {
    @Override
    public void drive() {
        System.out.println(">>> Комфорт-режим: плавные маневры, средняя скорость, приоритет безопасности");
        System.out.println(">>> Цель: комфорт пассажиров и плавность хода");
    }

    @Override
    public String getStrategyName() {
        return "Комфортный режим";
    }
}
