package net.daum.android.cafe.activity.homemain;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.A;

public final class n {
    public static final int $stable = 8;
    public final Context a;
    public final Intent b;

    public n(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super();
        this.a = context0;
        Intent intent0 = new Intent(context0, HomeMainActivity.class);
        intent0.addFlags(0x24000000);
        this.b = intent0;
    }

    public final n flags(int v) {
        this.b.setFlags(v);
        return this;
    }

    public final Intent get() {
        return this.b;
    }

    public final void start() {
        this.a.startActivity(this.b);
    }
}

