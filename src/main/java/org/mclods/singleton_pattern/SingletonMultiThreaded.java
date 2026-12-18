package org.mclods.singleton_pattern;

public class SingletonMultiThreaded {
    private static volatile SingletonMultiThreaded uniqueInstance;

    private final int value;

    private SingletonMultiThreaded(int value) {
        this.value = value;
    }

    public static SingletonMultiThreaded getInstance() {
        if (uniqueInstance == null) {
            synchronized (SingletonMultiThreaded.class) {
                if (uniqueInstance == null) {
                    uniqueInstance = new SingletonMultiThreaded(1234);
                }
            }
        }

        return uniqueInstance;
    }

    public int getValue() {
        return value;
    }
}
