package io.reactivex.internal.operators.single;

import A7.o;
import v7.A;
import v7.U;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class SingleInternalHelper.ToObservable extends Enum implements o {
    private static final SingleInternalHelper.ToObservable[] $VALUES;
    public static final enum SingleInternalHelper.ToObservable INSTANCE;

    static {
        SingleInternalHelper.ToObservable.INSTANCE = new SingleInternalHelper.ToObservable("INSTANCE", 0);
        SingleInternalHelper.ToObservable.$VALUES = new SingleInternalHelper.ToObservable[]{SingleInternalHelper.ToObservable.INSTANCE};
    }

    private SingleInternalHelper.ToObservable(String s, int v) {
        super(s, v);
    }

    @Override  // A7.o
    public Object apply(Object object0) {
        return this.apply(((U)object0));
    }

    public A apply(U u0) {
        return new t0(u0);
    }

    public static SingleInternalHelper.ToObservable valueOf(String s) {
        return (SingleInternalHelper.ToObservable)Enum.valueOf(SingleInternalHelper.ToObservable.class, s);
    }

    public static SingleInternalHelper.ToObservable[] values() {
        return (SingleInternalHelper.ToObservable[])SingleInternalHelper.ToObservable.$VALUES.clone();
    }
}

