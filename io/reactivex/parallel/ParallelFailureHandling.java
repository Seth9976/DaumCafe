package io.reactivex.parallel;

import A7.c;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class ParallelFailureHandling extends Enum implements c {
    private static final ParallelFailureHandling[] $VALUES;
    public static final enum ParallelFailureHandling ERROR;
    public static final enum ParallelFailureHandling RETRY;
    public static final enum ParallelFailureHandling SKIP;
    public static final enum ParallelFailureHandling STOP;

    static {
        ParallelFailureHandling.STOP = new ParallelFailureHandling("STOP", 0);
        ParallelFailureHandling.ERROR = new ParallelFailureHandling("ERROR", 1);
        ParallelFailureHandling.SKIP = new ParallelFailureHandling("SKIP", 2);
        ParallelFailureHandling.RETRY = new ParallelFailureHandling("RETRY", 3);
        ParallelFailureHandling.$VALUES = new ParallelFailureHandling[]{ParallelFailureHandling.STOP, ParallelFailureHandling.ERROR, ParallelFailureHandling.SKIP, ParallelFailureHandling.RETRY};
    }

    private ParallelFailureHandling(String s, int v) {
        super(s, v);
    }

    public ParallelFailureHandling apply(Long long0, Throwable throwable0) {
        return this;
    }

    @Override  // A7.c
    public Object apply(Object object0, Object object1) {
        return this.apply(((Long)object0), ((Throwable)object1));
    }

    public static ParallelFailureHandling valueOf(String s) {
        return (ParallelFailureHandling)Enum.valueOf(ParallelFailureHandling.class, s);
    }

    public static ParallelFailureHandling[] values() {
        return (ParallelFailureHandling[])ParallelFailureHandling.$VALUES.clone();
    }
}

