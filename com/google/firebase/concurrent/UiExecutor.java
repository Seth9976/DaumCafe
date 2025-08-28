package com.google.firebase.concurrent;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class UiExecutor extends Enum implements Executor {
    private static final UiExecutor[] $VALUES;
    @SuppressLint({"ThreadPoolCreation"})
    private static final Handler HANDLER;
    public static final enum UiExecutor INSTANCE;

    static {
        UiExecutor.INSTANCE = new UiExecutor("INSTANCE", 0);
        UiExecutor.$VALUES = new UiExecutor[]{UiExecutor.INSTANCE};
        UiExecutor.HANDLER = new Handler(Looper.getMainLooper());
    }

    private UiExecutor(String s, int v) {
        super(s, v);
    }

    @Override
    public void execute(Runnable runnable0) {
        UiExecutor.HANDLER.post(runnable0);
    }

    public static UiExecutor valueOf(String s) {
        return (UiExecutor)Enum.valueOf(UiExecutor.class, s);
    }

    public static UiExecutor[] values() {
        return (UiExecutor[])UiExecutor.$VALUES.clone();
    }
}

