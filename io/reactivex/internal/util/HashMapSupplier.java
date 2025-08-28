package io.reactivex.internal.util;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class HashMapSupplier extends Enum implements Callable {
    private static final HashMapSupplier[] $VALUES;
    public static final enum HashMapSupplier INSTANCE;

    static {
        HashMapSupplier.INSTANCE = new HashMapSupplier("INSTANCE", 0);
        HashMapSupplier.$VALUES = new HashMapSupplier[]{HashMapSupplier.INSTANCE};
    }

    private HashMapSupplier(String s, int v) {
        super(s, v);
    }

    public static Callable asCallable() {
        return HashMapSupplier.INSTANCE;
    }

    @Override
    public Object call() {
        return this.call();
    }

    public Map call() {
        return new HashMap();
    }

    public static HashMapSupplier valueOf(String s) {
        return (HashMapSupplier)Enum.valueOf(HashMapSupplier.class, s);
    }

    public static HashMapSupplier[] values() {
        return (HashMapSupplier[])HashMapSupplier.$VALUES.clone();
    }
}

