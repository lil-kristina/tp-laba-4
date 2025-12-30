package behavioralPatterns.strategy;

public class SportDrivingStrategy implements DrivingStrategy {
    @Override
    public void drive() {
        System.out.println(">>> Спорт-режим: резкие ускорения, поздние переключения, высокая скорость");
        System.out.println(">>> Цель: максимальная динамика и удовольствие от вождения");
    }

    @Override
    public String getStrategyName() {
        return "Спортивный режим";
    }
}
