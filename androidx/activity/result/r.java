package androidx.activity.result;

import j.f;
import j.j;
import kotlin.jvm.internal.A;

public final class r {
    public j a;

    public r() {
        super();
        this.a = f.INSTANCE;
    }

    public final s build() {
        s s0 = new s();
        s0.setMediaType$activity_release(this.a);
        return s0;
    }

    public final r setMediaType(j j0) {
        A.checkNotNullParameter(j0, "mediaType");
        this.a = j0;
        return this;
    }
}

