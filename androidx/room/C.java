package androidx.room;

import B1.b;
import Tc.d;
import kotlin.jvm.internal.A;

public final class c implements B1.c {
    public final B1.c a;
    public final e b;

    public c(e e0, B1.c c0) {
        A.checkNotNullParameter(c0, "actual");
        this.b = e0;
        super();
        this.a = c0;
    }

    @Override  // B1.c
    public b open(String s) {
        A.checkNotNullParameter(s, "fileName");
        String s1 = this.b.resolveFileName$room_runtime_release(s);
        return this.b.a || this.b.b || A.areEqual(s1, ":memory:") ? ((b)new z1.c(s1, false).withLock(new d(this.b, 3, this, s1), new androidx.room.b(s1))) : ((b)new z1.c(s1, true).withLock(new d(this.b, 3, this, s1), new androidx.room.b(s1)));
    }
}

