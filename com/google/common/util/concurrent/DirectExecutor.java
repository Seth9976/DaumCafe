package com.google.common.util.concurrent;

import java.util.concurrent.Executor;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class DirectExecutor extends Enum implements Executor {
    private static final DirectExecutor[] $VALUES;
    public static final enum DirectExecutor INSTANCE;

    private static DirectExecutor[] $values() [...] // Inlined contents

    static {
        DirectExecutor.INSTANCE = new DirectExecutor("INSTANCE", 0);
        DirectExecutor.$VALUES = new DirectExecutor[]{DirectExecutor.INSTANCE};
    }

    private DirectExecutor(String s, int v) {
        super(s, v);
    }

    @Override
    public void execute(Runnable runnable0) {
        runnable0.run();
    }

    @Override
    public String toString() {
        return "MoreExecutors.directExecutor()";
    }

    public static DirectExecutor valueOf(String s) {
        return (DirectExecutor)Enum.valueOf(DirectExecutor.class, s);
    }

    public static DirectExecutor[] values() {
        return (DirectExecutor[])DirectExecutor.$VALUES.clone();
    }
}

