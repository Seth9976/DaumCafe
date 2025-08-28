package io.reactivex.observers;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public abstract class BaseTestConsumer.TestWaitStrategy extends Enum implements Runnable {
    private static final BaseTestConsumer.TestWaitStrategy[] $VALUES;
    public static final enum BaseTestConsumer.TestWaitStrategy SLEEP_1000MS;
    public static final enum BaseTestConsumer.TestWaitStrategy SLEEP_100MS;
    public static final enum BaseTestConsumer.TestWaitStrategy SLEEP_10MS;
    public static final enum BaseTestConsumer.TestWaitStrategy SLEEP_1MS;
    public static final enum BaseTestConsumer.TestWaitStrategy SPIN;
    public static final enum BaseTestConsumer.TestWaitStrategy YIELD;

    static {
        io.reactivex.observers.BaseTestConsumer.TestWaitStrategy.1 baseTestConsumer$TestWaitStrategy$10 = new BaseTestConsumer.TestWaitStrategy("SPIN", 0) {
            {
                super(s, v, null);
            }

            @Override  // io.reactivex.observers.BaseTestConsumer$TestWaitStrategy
            public void run() {
            }
        };
        BaseTestConsumer.TestWaitStrategy.SPIN = baseTestConsumer$TestWaitStrategy$10;
        io.reactivex.observers.BaseTestConsumer.TestWaitStrategy.2 baseTestConsumer$TestWaitStrategy$20 = new BaseTestConsumer.TestWaitStrategy("YIELD", 1) {
            {
                super(s, v, null);
            }

            @Override  // io.reactivex.observers.BaseTestConsumer$TestWaitStrategy
            public void run() {
                Thread.yield();
            }
        };
        BaseTestConsumer.TestWaitStrategy.YIELD = baseTestConsumer$TestWaitStrategy$20;
        io.reactivex.observers.BaseTestConsumer.TestWaitStrategy.3 baseTestConsumer$TestWaitStrategy$30 = new BaseTestConsumer.TestWaitStrategy("SLEEP_1MS", 2) {
            {
                super(s, v, null);
            }

            @Override  // io.reactivex.observers.BaseTestConsumer$TestWaitStrategy
            public void run() {
                BaseTestConsumer.TestWaitStrategy.sleep(1);
            }
        };
        BaseTestConsumer.TestWaitStrategy.SLEEP_1MS = baseTestConsumer$TestWaitStrategy$30;
        io.reactivex.observers.BaseTestConsumer.TestWaitStrategy.4 baseTestConsumer$TestWaitStrategy$40 = new BaseTestConsumer.TestWaitStrategy("SLEEP_10MS", 3) {
            {
                super(s, v, null);
            }

            @Override  // io.reactivex.observers.BaseTestConsumer$TestWaitStrategy
            public void run() {
                BaseTestConsumer.TestWaitStrategy.sleep(10);
            }
        };
        BaseTestConsumer.TestWaitStrategy.SLEEP_10MS = baseTestConsumer$TestWaitStrategy$40;
        io.reactivex.observers.BaseTestConsumer.TestWaitStrategy.5 baseTestConsumer$TestWaitStrategy$50 = new BaseTestConsumer.TestWaitStrategy("SLEEP_100MS", 4) {
            {
                super(s, v, null);
            }

            @Override  // io.reactivex.observers.BaseTestConsumer$TestWaitStrategy
            public void run() {
                BaseTestConsumer.TestWaitStrategy.sleep(100);
            }
        };
        BaseTestConsumer.TestWaitStrategy.SLEEP_100MS = baseTestConsumer$TestWaitStrategy$50;
        io.reactivex.observers.BaseTestConsumer.TestWaitStrategy.6 baseTestConsumer$TestWaitStrategy$60 = new BaseTestConsumer.TestWaitStrategy("SLEEP_1000MS", 5) {
            {
                super(s, v, null);
            }

            @Override  // io.reactivex.observers.BaseTestConsumer$TestWaitStrategy
            public void run() {
                BaseTestConsumer.TestWaitStrategy.sleep(1000);
            }
        };
        BaseTestConsumer.TestWaitStrategy.SLEEP_1000MS = baseTestConsumer$TestWaitStrategy$60;
        BaseTestConsumer.TestWaitStrategy.$VALUES = new BaseTestConsumer.TestWaitStrategy[]{baseTestConsumer$TestWaitStrategy$10, baseTestConsumer$TestWaitStrategy$20, baseTestConsumer$TestWaitStrategy$30, baseTestConsumer$TestWaitStrategy$40, baseTestConsumer$TestWaitStrategy$50, baseTestConsumer$TestWaitStrategy$60};
    }

    private BaseTestConsumer.TestWaitStrategy(String s, int v) {
        super(s, v);
    }

    public BaseTestConsumer.TestWaitStrategy(String s, int v, a a0) {
        this(s, v);
    }

    @Override
    public abstract void run();

    public static void sleep(int v) {
        try {
            Thread.sleep(v);
        }
        catch(InterruptedException interruptedException0) {
            throw new RuntimeException(interruptedException0);
        }
    }

    public static BaseTestConsumer.TestWaitStrategy valueOf(String s) {
        return (BaseTestConsumer.TestWaitStrategy)Enum.valueOf(BaseTestConsumer.TestWaitStrategy.class, s);
    }

    public static BaseTestConsumer.TestWaitStrategy[] values() {
        return (BaseTestConsumer.TestWaitStrategy[])BaseTestConsumer.TestWaitStrategy.$VALUES.clone();
    }
}

