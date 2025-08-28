package io.reactivex.subscribers;

import oe.d;
import v7.o;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class TestSubscriber.EmptySubscriber extends Enum implements o {
    private static final TestSubscriber.EmptySubscriber[] $VALUES;
    public static final enum TestSubscriber.EmptySubscriber INSTANCE;

    static {
        TestSubscriber.EmptySubscriber.INSTANCE = new TestSubscriber.EmptySubscriber("INSTANCE", 0);
        TestSubscriber.EmptySubscriber.$VALUES = new TestSubscriber.EmptySubscriber[]{TestSubscriber.EmptySubscriber.INSTANCE};
    }

    private TestSubscriber.EmptySubscriber(String s, int v) {
        super(s, v);
    }

    @Override  // v7.o
    public void onComplete() {
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
    }

    @Override  // v7.o
    public void onNext(Object object0) {
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
    }

    public static TestSubscriber.EmptySubscriber valueOf(String s) {
        return (TestSubscriber.EmptySubscriber)Enum.valueOf(TestSubscriber.EmptySubscriber.class, s);
    }

    public static TestSubscriber.EmptySubscriber[] values() {
        return (TestSubscriber.EmptySubscriber[])TestSubscriber.EmptySubscriber.$VALUES.clone();
    }
}

