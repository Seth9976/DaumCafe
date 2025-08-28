package io.reactivex.internal.util;

import F7.a;
import io.reactivex.disposables.b;
import oe.c;
import oe.d;
import v7.H;
import v7.Q;
import v7.o;
import v7.t;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class EmptyComponent extends Enum implements b, d, H, Q, v7.d, o, t {
    private static final EmptyComponent[] $VALUES;
    public static final enum EmptyComponent INSTANCE;

    static {
        EmptyComponent.INSTANCE = new EmptyComponent("INSTANCE", 0);
        EmptyComponent.$VALUES = new EmptyComponent[]{EmptyComponent.INSTANCE};
    }

    private EmptyComponent(String s, int v) {
        super(s, v);
    }

    public static H asObserver() {
        return EmptyComponent.INSTANCE;
    }

    public static c asSubscriber() {
        return EmptyComponent.INSTANCE;
    }

    @Override  // oe.d
    public void cancel() {
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return true;
    }

    @Override  // v7.o, v7.H, v7.t, v7.d
    public void onComplete() {
    }

    @Override  // v7.o, v7.H, v7.t, v7.Q, v7.d
    public void onError(Throwable throwable0) {
        a.onError(throwable0);
    }

    @Override  // v7.o, v7.H
    public void onNext(Object object0) {
    }

    @Override  // v7.H, v7.t, v7.Q, v7.d
    public void onSubscribe(b b0) {
        b0.dispose();
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        d0.cancel();
    }

    @Override  // v7.t, v7.Q
    public void onSuccess(Object object0) {
    }

    @Override  // oe.d
    public void request(long v) {
    }

    public static EmptyComponent valueOf(String s) {
        return (EmptyComponent)Enum.valueOf(EmptyComponent.class, s);
    }

    public static EmptyComponent[] values() {
        return (EmptyComponent[])EmptyComponent.$VALUES.clone();
    }
}

