package io.reactivex.internal.operators.maybe;

import A7.o;
import oe.b;
import v7.w;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class MaybeToPublisher extends Enum implements o {
    private static final MaybeToPublisher[] $VALUES;
    public static final enum MaybeToPublisher INSTANCE;

    static {
        MaybeToPublisher.INSTANCE = new MaybeToPublisher("INSTANCE", 0);
        MaybeToPublisher.$VALUES = new MaybeToPublisher[]{MaybeToPublisher.INSTANCE};
    }

    private MaybeToPublisher(String s, int v) {
        super(s, v);
    }

    @Override  // A7.o
    public Object apply(Object object0) {
        return this.apply(((w)object0));
    }

    public b apply(w w0) {
        return new U0(w0);
    }

    public static o instance() {
        return MaybeToPublisher.INSTANCE;
    }

    public static MaybeToPublisher valueOf(String s) {
        return (MaybeToPublisher)Enum.valueOf(MaybeToPublisher.class, s);
    }

    public static MaybeToPublisher[] values() {
        return (MaybeToPublisher[])MaybeToPublisher.$VALUES.clone();
    }
}

