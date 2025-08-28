package net.daum.android.cafe.external.tiara;

import J8.h;
import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.D0;
import kotlinx.serialization.internal.t0;

@g
public final class f {
    public static final int $stable;
    public static final e Companion;
    public final String a;
    public final String b;

    static {
        f.Companion = new e(null);
    }

    public f(int v, String s, String s1, D0 d00) {
        if(3 != (v & 3)) {
            t0.throwMissingFieldException(v, 3, d.INSTANCE.getDescriptor());
        }
        super();
        this.a = s;
        this.b = s1;
    }

    public f(String s, String s1) {
        A.checkNotNullParameter(s, "title");
        A.checkNotNullParameter(s1, "body");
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

    public final f copy(String s, String s1) {
        A.checkNotNullParameter(s, "title");
        A.checkNotNullParameter(s1, "body");
        return new f(s, s1);
    }

    public static f copy$default(f f0, String s, String s1, int v, Object object0) {
        if((v & 1) != 0) {
            s = f0.a;
        }
        if((v & 2) != 0) {
            s1 = f0.b;
        }
        return f0.copy(s, s1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof f)) {
            return false;
        }
        return A.areEqual(this.a, ((f)object0).a) ? A.areEqual(this.b, ((f)object0).b) : false;
    }

    public final String getBody() {
        return this.b;
    }

    public static void getBody$annotations() {
    }

    public final String getTitle() {
        return this.a;
    }

    public static void getTitle$annotations() {
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("InputTxt(title=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", body=");
        return j0.r(stringBuilder0, this.b, ")");
    }

    public static final void write$Self$app_prodRelease(f f0, h h0, r r0) {
        h0.encodeStringElement(r0, 0, f0.a);
        h0.encodeStringElement(r0, 1, f0.b);
    }
}

