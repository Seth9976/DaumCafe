package io.reactivex.internal.operators.flowable;

import A7.g;
import oe.d;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class FlowableInternalHelper.RequestMax extends Enum implements g {
    private static final FlowableInternalHelper.RequestMax[] $VALUES;
    public static final enum FlowableInternalHelper.RequestMax INSTANCE;

    static {
        FlowableInternalHelper.RequestMax.INSTANCE = new FlowableInternalHelper.RequestMax("INSTANCE", 0);
        FlowableInternalHelper.RequestMax.$VALUES = new FlowableInternalHelper.RequestMax[]{FlowableInternalHelper.RequestMax.INSTANCE};
    }

    private FlowableInternalHelper.RequestMax(String s, int v) {
        super(s, v);
    }

    @Override  // A7.g
    public void accept(Object object0) {
        this.accept(((d)object0));
    }

    public void accept(d d0) {
        d0.request(0x7FFFFFFFFFFFFFFFL);
    }

    public static FlowableInternalHelper.RequestMax valueOf(String s) {
        return (FlowableInternalHelper.RequestMax)Enum.valueOf(FlowableInternalHelper.RequestMax.class, s);
    }

    public static FlowableInternalHelper.RequestMax[] values() {
        return (FlowableInternalHelper.RequestMax[])FlowableInternalHelper.RequestMax.$VALUES.clone();
    }
}

