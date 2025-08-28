package io.reactivex.internal.operators.single;

import A7.o;
import oe.b;
import v7.U;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class SingleInternalHelper.ToFlowable extends Enum implements o {
    private static final SingleInternalHelper.ToFlowable[] $VALUES;
    public static final enum SingleInternalHelper.ToFlowable INSTANCE;

    static {
        SingleInternalHelper.ToFlowable.INSTANCE = new SingleInternalHelper.ToFlowable("INSTANCE", 0);
        SingleInternalHelper.ToFlowable.$VALUES = new SingleInternalHelper.ToFlowable[]{SingleInternalHelper.ToFlowable.INSTANCE};
    }

    private SingleInternalHelper.ToFlowable(String s, int v) {
        super(s, v);
    }

    @Override  // A7.o
    public Object apply(Object object0) {
        return this.apply(((U)object0));
    }

    public b apply(U u0) {
        return new s0(u0);
    }

    public static SingleInternalHelper.ToFlowable valueOf(String s) {
        return (SingleInternalHelper.ToFlowable)Enum.valueOf(SingleInternalHelper.ToFlowable.class, s);
    }

    public static SingleInternalHelper.ToFlowable[] values() {
        return (SingleInternalHelper.ToFlowable[])SingleInternalHelper.ToFlowable.$VALUES.clone();
    }
}

