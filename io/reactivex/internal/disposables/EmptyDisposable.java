package io.reactivex.internal.disposables;

import C7.j;
import v7.H;
import v7.Q;
import v7.d;
import v7.t;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class EmptyDisposable extends Enum implements j {
    private static final EmptyDisposable[] $VALUES;
    public static final enum EmptyDisposable INSTANCE;
    public static final enum EmptyDisposable NEVER;

    static {
        EmptyDisposable.INSTANCE = new EmptyDisposable("INSTANCE", 0);
        EmptyDisposable.NEVER = new EmptyDisposable("NEVER", 1);
        EmptyDisposable.$VALUES = new EmptyDisposable[]{EmptyDisposable.INSTANCE, EmptyDisposable.NEVER};
    }

    private EmptyDisposable(String s, int v) {
        super(s, v);
    }

    @Override  // C7.j
    public void clear() {
    }

    public static void complete(H h0) {
        h0.onSubscribe(EmptyDisposable.INSTANCE);
        h0.onComplete();
    }

    public static void complete(d d0) {
        d0.onSubscribe(EmptyDisposable.INSTANCE);
        d0.onComplete();
    }

    public static void complete(t t0) {
        t0.onSubscribe(EmptyDisposable.INSTANCE);
        t0.onComplete();
    }

    @Override  // C7.j
    public void dispose() {
    }

    public static void error(Throwable throwable0, H h0) {
        h0.onSubscribe(EmptyDisposable.INSTANCE);
        h0.onError(throwable0);
    }

    public static void error(Throwable throwable0, Q q0) {
        q0.onSubscribe(EmptyDisposable.INSTANCE);
        q0.onError(throwable0);
    }

    public static void error(Throwable throwable0, d d0) {
        d0.onSubscribe(EmptyDisposable.INSTANCE);
        d0.onError(throwable0);
    }

    public static void error(Throwable throwable0, t t0) {
        t0.onSubscribe(EmptyDisposable.INSTANCE);
        t0.onError(throwable0);
    }

    @Override  // C7.j
    public boolean isDisposed() {
        return this == EmptyDisposable.INSTANCE;
    }

    @Override  // C7.j
    public boolean isEmpty() {
        return true;
    }

    @Override  // C7.j
    public boolean offer(Object object0) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override  // C7.j
    public boolean offer(Object object0, Object object1) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override  // C7.j
    public Object poll() {
        return null;
    }

    @Override  // C7.j
    public int requestFusion(int v) {
        return v & 2;
    }

    public static EmptyDisposable valueOf(String s) {
        return (EmptyDisposable)Enum.valueOf(EmptyDisposable.class, s);
    }

    public static EmptyDisposable[] values() {
        return (EmptyDisposable[])EmptyDisposable.$VALUES.clone();
    }
}

