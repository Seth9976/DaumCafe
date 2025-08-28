package com.google.firebase.concurrent;

import java.util.concurrent.Executor;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class FirebaseExecutors.DirectExecutor extends Enum implements Executor {
    private static final FirebaseExecutors.DirectExecutor[] $VALUES;
    public static final enum FirebaseExecutors.DirectExecutor INSTANCE;

    static {
        FirebaseExecutors.DirectExecutor.INSTANCE = new FirebaseExecutors.DirectExecutor("INSTANCE", 0);
        FirebaseExecutors.DirectExecutor.$VALUES = new FirebaseExecutors.DirectExecutor[]{FirebaseExecutors.DirectExecutor.INSTANCE};
    }

    private FirebaseExecutors.DirectExecutor(String s, int v) {
        super(s, v);
    }

    @Override
    public void execute(Runnable runnable0) {
        runnable0.run();
    }

    public static FirebaseExecutors.DirectExecutor valueOf(String s) {
        return (FirebaseExecutors.DirectExecutor)Enum.valueOf(FirebaseExecutors.DirectExecutor.class, s);
    }

    public static FirebaseExecutors.DirectExecutor[] values() {
        return (FirebaseExecutors.DirectExecutor[])FirebaseExecutors.DirectExecutor.$VALUES.clone();
    }
}

