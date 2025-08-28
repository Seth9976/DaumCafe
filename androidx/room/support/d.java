package androidx.room.support;

import U7.l;
import android.content.ContentValues;
import kotlin.jvm.internal.A;

public final class d implements l {
    public final String b;
    public final int c;
    public final ContentValues d;
    public final String e;
    public final Object[] f;

    public d(String s, int v, ContentValues contentValues0, String s1, Object[] arr_object) {
        super();
        this.b = s;
        this.c = v;
        this.d = contentValues0;
        this.e = s1;
        this.f = arr_object;
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        A.checkNotNullParameter(((C1.d)object0), "db");
        return ((C1.d)object0).update(this.b, this.c, this.d, this.e, this.f);
    }
}

