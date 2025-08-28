package androidx.room;

import U7.l;
import androidx.room.util.c;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;

public final class a0 extends o0 {
    public final l i;

    public a0(RoomDatabase roomDatabase0, u u0, boolean z, String[] arr_s, l l0) {
        A.checkNotNullParameter(roomDatabase0, "database");
        A.checkNotNullParameter(u0, "container");
        A.checkNotNullParameter(arr_s, "tableNames");
        A.checkNotNullParameter(l0, "lambdaFunction");
        super(roomDatabase0, u0, z, arr_s, null);
        this.i = l0;
    }

    @Override  // androidx.room.o0
    public Object compute(d d0) {
        return c.performSuspending(this.a, true, this.c, this.i, d0);
    }
}

