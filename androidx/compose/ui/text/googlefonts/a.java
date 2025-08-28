package androidx.compose.ui.text.googlefonts;

import D0.h;
import D0.q;
import D0.r;
import android.content.Context;
import android.os.Handler;

public final class a implements c {
    public static final a INSTANCE;

    static {
        a.INSTANCE = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.compose.ui.text.googlefonts.c
    public void requestFont(Context context0, h h0, int v, Handler handler0, q q0) {
        r.requestFont(context0, h0, v, false, 0, handler0, q0);
    }
}

