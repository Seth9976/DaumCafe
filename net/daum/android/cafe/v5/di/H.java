package net.daum.android.cafe.v5.di;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.inputmethod.InputMethodManager;
import androidx.work.V;
import kotlin.jvm.internal.A;

public final class h {
    public static final int $stable;
    public static final h INSTANCE;

    static {
        h.INSTANCE = new h();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final InputMethodManager provideInputMethodManager(Context context0) {
        A.checkNotNullParameter(context0, "context");
        Object object0 = context0.getSystemService("input_method");
        A.checkNotNull(object0, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        return (InputMethodManager)object0;
    }

    public final Handler provideMainHandler() {
        return new Handler(Looper.getMainLooper());
    }

    public final V provideWorkManager(Context context0) {
        A.checkNotNullParameter(context0, "context");
        V v0 = V.getInstance(context0);
        A.checkNotNullExpressionValue(v0, "getInstance(...)");
        return v0;
    }
}

