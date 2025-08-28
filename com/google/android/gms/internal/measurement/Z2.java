package com.google.android.gms.internal.measurement;

import android.content.Context;
import com.google.common.base.E0;

public final class z2 {
    public final Context a;
    public final E0 b;

    public z2(Context context0, E0 e00) {
        super();
        this.a = context0;
        this.b = e00;
    }

    @Override
    public final boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof z2 && this.a.equals(((z2)object0).a)) {
            E0 e00 = ((z2)object0).b;
            return this.b == null ? e00 == null : this.b.equals(e00);
        }
        return false;
    }

    @Override
    public final int hashCode() {
        int v = this.a.hashCode();
        return this.b == null ? (v ^ 1000003) * 1000003 : (v ^ 1000003) * 1000003 ^ this.b.hashCode();
    }

    @Override
    public final String toString() {
        return "FlagsContext{context=" + this.a + ", hermeticFileOverrides=" + this.b + "}";
    }
}

