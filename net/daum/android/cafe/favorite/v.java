package net.daum.android.cafe.favorite;

import android.content.Context;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.util.x0;

public final class v {
    public static final int $stable = 8;
    public final Context a;
    public final a b;
    public final u c;
    public final k d;
    public final x e;

    public v(Context context0, a a0, u u0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(a0, "info");
        A.checkNotNullParameter(u0, "listener");
        super();
        this.a = context0;
        this.b = a0;
        this.c = u0;
        this.d = new k(a0);
        this.e = new x();
    }

    public final void a() {
        int v = this.d.getSuccessMessageResId();
        x0.showToast(this.a, v);
        ((net.daum.android.cafe.activity.myhome.k)this.c).onSuccess();
    }

    public static final void access$onError(v v0, Throwable throwable0) {
        int v1 = v0.d.getErrorMessageResId(throwable0);
        x0.showToast(v0.a, v1);
    }

    public final void request() {
        s s0 = new s(this, 0);
        this.d.checkThenAction(this.a, s0);
        this.d.sendTiara();
    }
}

