package com.kakao.adfit.j;

import android.content.Context;
import com.kakao.adfit.n.t;
import kotlin.jvm.internal.A;

public final class a implements f {
    private final Context a;

    public a(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super();
        Context context1 = context0.getApplicationContext();
        A.checkNotNullExpressionValue(context1, "context.applicationContext");
        this.a = context1;
    }

    @Override  // com.kakao.adfit.j.f
    public boolean a() {
        return t.c(this.a);
    }
}

