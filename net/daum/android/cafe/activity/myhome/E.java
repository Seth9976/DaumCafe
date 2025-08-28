package net.daum.android.cafe.activity.myhome;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.A;

public final class e {
    public static final int $stable = 8;
    public final Context a;
    public final Intent b;

    public e(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super();
        this.a = context0;
        this.b = new Intent(context0, EditMyCafeActivity.class);
    }

    public final e flags(int v) {
        this.b.setFlags(v);
        return this;
    }

    public final Intent get() {
        return this.b;
    }

    public final void start() {
        this.a.startActivity(this.b);
    }

    public final void startForResult(int v) {
        Context context0 = this.a;
        Intent intent0 = this.b;
        if(context0 instanceof Activity) {
            ((Activity)context0).startActivityForResult(intent0, v);
            return;
        }
        context0.startActivity(intent0);
    }
}

