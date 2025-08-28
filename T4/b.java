package t4;

import com.google.android.gms.common.api.f;
import com.google.android.gms.common.api.j;
import u4.r;

public final class b {
    public final int a;
    public final j b;
    public final f c;
    public final String d;

    public b(j j0, f f0, String s) {
        super();
        this.b = j0;
        this.c = f0;
        this.d = s;
        this.a = r.hashCode(new Object[]{j0, f0, s});
    }

    @Override
    public final boolean equals(Object object0) {
        if(object0 == null) {
            return false;
        }
        if(object0 == this) {
            return true;
        }
        return object0 instanceof b ? r.equal(this.b, ((b)object0).b) && r.equal(this.c, ((b)object0).c) && r.equal(this.d, ((b)object0).d) : false;
    }

    @Override
    public final int hashCode() {
        return this.a;
    }

    public static b zaa(j j0, f f0, String s) {
        return new b(j0, f0, s);
    }

    public final String zab() {
        return this.b.zad();
    }
}

