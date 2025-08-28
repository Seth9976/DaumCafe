package net.daum.android.cafe.v5.domain.base;

import J8.h;
import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.D0;
import kotlinx.serialization.internal.t0;

@g
public final class w {
    public static final int $stable;
    public static final v Companion;
    public final String a;
    public final String b;

    static {
        w.Companion = new v(null);
    }

    public w(int v, String s, String s1, D0 d00) {
        if(3 != (v & 3)) {
            t0.throwMissingFieldException(v, 3, u.INSTANCE.getDescriptor());
        }
        super();
        this.a = s;
        this.b = s1;
    }

    public w(String s, String s1) {
        A.checkNotNullParameter(s, "message");
        A.checkNotNullParameter(s1, "stackTrace");
        super();
        this.a = s;
        this.b = s1;
    }

    public final String component1() {
        return this.a;
    }

    public final String component2() {
        return this.b;
    }

    public final w copy(String s, String s1) {
        A.checkNotNullParameter(s, "message");
        A.checkNotNullParameter(s1, "stackTrace");
        return new w(s, s1);
    }

    public static w copy$default(w w0, String s, String s1, int v, Object object0) {
        if((v & 1) != 0) {
            s = w0.a;
        }
        if((v & 2) != 0) {
            s1 = w0.b;
        }
        return w0.copy(s, s1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof w)) {
            return false;
        }
        return A.areEqual(this.a, ((w)object0).a) ? A.areEqual(this.b, ((w)object0).b) : false;
    }

    public final String getMessage() {
        return this.a;
    }

    public static void getMessage$annotations() {
    }

    public final String getStackTrace() {
        return this.b;
    }

    public static void getStackTrace$annotations() {
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("ExposedException(message=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", stackTrace=");
        return j0.r(stringBuilder0, this.b, ")");
    }

    public static final void write$Self$app_prodRelease(w w0, h h0, r r0) {
        h0.encodeStringElement(r0, 0, w0.a);
        h0.encodeStringElement(r0, 1, w0.b);
    }
}

