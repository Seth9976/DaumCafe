package io.reactivex.internal.functions;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Callable;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class Functions.HashSetCallable extends Enum implements Callable {
    private static final Functions.HashSetCallable[] $VALUES;
    public static final enum Functions.HashSetCallable INSTANCE;

    static {
        Functions.HashSetCallable.INSTANCE = new Functions.HashSetCallable("INSTANCE", 0);
        Functions.HashSetCallable.$VALUES = new Functions.HashSetCallable[]{Functions.HashSetCallable.INSTANCE};
    }

    private Functions.HashSetCallable(String s, int v) {
        super(s, v);
    }

    @Override
    public Object call() {
        return this.call();
    }

    public Set call() {
        return new HashSet();
    }

    public static Functions.HashSetCallable valueOf(String s) {
        return (Functions.HashSetCallable)Enum.valueOf(Functions.HashSetCallable.class, s);
    }

    public static Functions.HashSetCallable[] values() {
        return (Functions.HashSetCallable[])Functions.HashSetCallable.$VALUES.clone();
    }
}

