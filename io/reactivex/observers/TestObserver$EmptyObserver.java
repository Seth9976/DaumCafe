package io.reactivex.observers;

import io.reactivex.disposables.b;
import v7.H;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class TestObserver.EmptyObserver extends Enum implements H {
    private static final TestObserver.EmptyObserver[] $VALUES;
    public static final enum TestObserver.EmptyObserver INSTANCE;

    static {
        TestObserver.EmptyObserver.INSTANCE = new TestObserver.EmptyObserver("INSTANCE", 0);
        TestObserver.EmptyObserver.$VALUES = new TestObserver.EmptyObserver[]{TestObserver.EmptyObserver.INSTANCE};
    }

    private TestObserver.EmptyObserver(String s, int v) {
        super(s, v);
    }

    @Override  // v7.H
    public void onComplete() {
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
    }

    @Override  // v7.H
    public void onNext(Object object0) {
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
    }

    public static TestObserver.EmptyObserver valueOf(String s) {
        return (TestObserver.EmptyObserver)Enum.valueOf(TestObserver.EmptyObserver.class, s);
    }

    public static TestObserver.EmptyObserver[] values() {
        return (TestObserver.EmptyObserver[])TestObserver.EmptyObserver.$VALUES.clone();
    }
}

