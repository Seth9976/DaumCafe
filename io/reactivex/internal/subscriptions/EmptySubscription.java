package io.reactivex.internal.subscriptions;

import C7.l;
import oe.c;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class EmptySubscription extends Enum implements l {
    private static final EmptySubscription[] $VALUES;
    public static final enum EmptySubscription INSTANCE;

    static {
        EmptySubscription.INSTANCE = new EmptySubscription("INSTANCE", 0);
        EmptySubscription.$VALUES = new EmptySubscription[]{EmptySubscription.INSTANCE};
    }

    private EmptySubscription(String s, int v) {
        super(s, v);
    }

    @Override  // C7.l
    public void cancel() {
    }

    @Override  // C7.l
    public void clear() {
    }

    public static void complete(c c0) {
        c0.onSubscribe(EmptySubscription.INSTANCE);
        c0.onComplete();
    }

    public static void error(Throwable throwable0, c c0) {
        c0.onSubscribe(EmptySubscription.INSTANCE);
        c0.onError(throwable0);
    }

    @Override  // C7.l
    public boolean isEmpty() {
        return true;
    }

    @Override  // C7.l
    public boolean offer(Object object0) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override  // C7.l
    public boolean offer(Object object0, Object object1) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override  // C7.l
    public Object poll() {
        return null;
    }

    @Override  // C7.l
    public void request(long v) {
        SubscriptionHelper.validate(v);
    }

    @Override  // C7.l
    public int requestFusion(int v) {
        return v & 2;
    }

    @Override
    public String toString() {
        return "EmptySubscription";
    }

    public static EmptySubscription valueOf(String s) {
        return (EmptySubscription)Enum.valueOf(EmptySubscription.class, s);
    }

    public static EmptySubscription[] values() {
        return (EmptySubscription[])EmptySubscription.$VALUES.clone();
    }
}

