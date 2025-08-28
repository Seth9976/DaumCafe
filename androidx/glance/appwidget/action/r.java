package androidx.glance.appwidget.action;

import a1.e;
import a1.f;
import a1.g;
import a1.k;
import android.content.Intent;
import android.os.Bundle;
import kotlin.jvm.internal.s;

public final class r implements k {
    public static final int $stable = 8;
    public final Intent a;
    public final f b;
    public final Bundle c;

    public r(Intent intent0, f f0, Bundle bundle0) {
        super();
        this.a = intent0;
        this.b = f0;
        this.c = bundle0;
    }

    public r(Intent intent0, f f0, Bundle bundle0, int v, s s0) {
        if((v & 2) != 0) {
            f0 = g.actionParametersOf(new e[0]);
        }
        this(intent0, f0, bundle0);
    }

    @Override  // a1.k
    public Bundle getActivityOptions() {
        return this.c;
    }

    public final Intent getIntent() {
        return this.a;
    }

    @Override  // a1.k
    public f getParameters() {
        return this.b;
    }
}

