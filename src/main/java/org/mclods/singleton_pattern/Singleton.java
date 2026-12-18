package org.mclods.singleton_pattern;

public class Singleton {
    public static Singleton uniqueInstance = null;

    private final int value;

    private Singleton(int value) {
        this.value = value;
    }

    public static Singleton getInstance() {
        if (uniqueInstance == null) {
            uniqueInstance = new Singleton(123);
        }

        return uniqueInstance;
    }

    public int getValue() {
        return value;
    }
}
