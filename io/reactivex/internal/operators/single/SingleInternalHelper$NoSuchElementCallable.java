package io.reactivex.internal.operators.single;

import java.util.NoSuchElementException;
import java.util.concurrent.Callable;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class SingleInternalHelper.NoSuchElementCallable extends Enum implements Callable {
    private static final SingleInternalHelper.NoSuchElementCallable[] $VALUES;
    public static final enum SingleInternalHelper.NoSuchElementCallable INSTANCE;

    static {
        SingleInternalHelper.NoSuchElementCallable.INSTANCE = new SingleInternalHelper.NoSuchElementCallable("INSTANCE", 0);
        SingleInternalHelper.NoSuchElementCallable.$VALUES = new SingleInternalHelper.NoSuchElementCallable[]{SingleInternalHelper.NoSuchElementCallable.INSTANCE};
    }

    private SingleInternalHelper.NoSuchElementCallable(String s, int v) {
        super(s, v);
    }

    @Override
    public Object call() {
        return this.call();
    }

    public NoSuchElementException call() {
        return new NoSuchElementException();
    }

    public static SingleInternalHelper.NoSuchElementCallable valueOf(String s) {
        return (SingleInternalHelper.NoSuchElementCallable)Enum.valueOf(SingleInternalHelper.NoSuchElementCallable.class, s);
    }

    public static SingleInternalHelper.NoSuchElementCallable[] values() {
        return (SingleInternalHelper.NoSuchElementCallable[])SingleInternalHelper.NoSuchElementCallable.$VALUES.clone();
    }
}

