package io.reactivex.internal.util;

import A7.o;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class ArrayListSupplier extends Enum implements o, Callable {
    private static final ArrayListSupplier[] $VALUES;
    public static final enum ArrayListSupplier INSTANCE;

    static {
        ArrayListSupplier.INSTANCE = new ArrayListSupplier("INSTANCE", 0);
        ArrayListSupplier.$VALUES = new ArrayListSupplier[]{ArrayListSupplier.INSTANCE};
    }

    private ArrayListSupplier(String s, int v) {
        super(s, v);
    }

    @Override  // A7.o
    public Object apply(Object object0) {
        return this.apply(object0);
    }

    public List apply(Object object0) {
        return new ArrayList();
    }

    public static Callable asCallable() {
        return ArrayListSupplier.INSTANCE;
    }

    public static o asFunction() {
        return ArrayListSupplier.INSTANCE;
    }

    @Override
    public Object call() {
        return this.call();
    }

    public List call() {
        return new ArrayList();
    }

    public static ArrayListSupplier valueOf(String s) {
        return (ArrayListSupplier)Enum.valueOf(ArrayListSupplier.class, s);
    }

    public static ArrayListSupplier[] values() {
        return (ArrayListSupplier[])ArrayListSupplier.$VALUES.clone();
    }
}

