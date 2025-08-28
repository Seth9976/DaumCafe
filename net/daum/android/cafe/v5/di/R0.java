package net.daum.android.cafe.v5.di;

import U7.p;
import androidx.datastore.core.i;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlinx.coroutines.flow.h;

public final class r0 implements i {
    public static final int $stable = 8;
    public final i a;
    public final String b;

    public r0(i i0, String s) {
        A.checkNotNullParameter(i0, "dataStore");
        super();
        this.a = i0;
        this.b = s;
    }

    public r0(i i0, String s, int v, s s1) {
        if((v & 2) != 0) {
            s = null;
        }
        this(i0, s);
    }

    @Override  // androidx.datastore.core.i
    public h getData() {
        return this.a.getData();
    }

    public final i getDataStore() {
        return this.a;
    }

    public final String getUserId() {
        return this.b;
    }

    @Override  // androidx.datastore.core.i
    public Object updateData(p p0, d d0) {
        return this.a.updateData(p0, d0);
    }
}

