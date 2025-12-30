package behavioralPatterns.strategy;

public class EcoDrivingStrategy implements DrivingStrategy {
    @Override
    public void drive() {
        System.out.println(">>> Эко-режим: плавные ускорения, ранние переключения, скорость до 90 км/ч");
        System.out.println(">>> Цель: минимальный расход топлива");
    }

    @Override
    public String getStrategyName() {
        return "Экономичный режим";
    }
}
