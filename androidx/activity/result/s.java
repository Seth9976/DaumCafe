package androidx.activity.result;

import j.f;
import j.j;
import kotlin.jvm.internal.A;

public final class s {
    public j a;

    public s() {
        super();
        this.a = f.INSTANCE;
    }

    public final j getMediaType() {
        return this.a;
    }

    public final void setMediaType$activity_release(j j0) {
        A.checkNotNullParameter(j0, "<set-?>");
        this.a = j0;
    }
}

