package androidx.room.driver;

import U7.p;
import androidx.room.coroutines.g;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;

public final class b implements g {
    public final c b;

    public b(c c0) {
        A.checkNotNullParameter(c0, "supportDriver");
        super();
        this.b = c0;
    }

    @Override  // androidx.room.coroutines.g
    public void close() {
        this.b.getOpenHelper().close();
    }

    public final c getSupportDriver$room_runtime_release() {
        return this.b;
    }

    @Override  // androidx.room.coroutines.g
    public Object useConnection(boolean z, p p0, d d0) {
        c c0 = this.b;
        String s = c0.getOpenHelper().getDatabaseName();
        if(s == null) {
            s = ":memory:";
        }
        return p0.invoke(new f(c0.open(s)), d0);
    }
}

