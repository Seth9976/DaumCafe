package net.daum.android.cafe.external;

import android.net.Uri.Builder;
import android.net.Uri;
import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class o extends q {
    public static final int $stable;
    public static final n Companion;
    public final String b;

    static {
        o.Companion = new n(null);
        o.$stable = 8;
    }

    public o(String s) {
        A.checkNotNullParameter(s, "schemeParameter");
        Uri uri0 = new Uri.Builder().scheme("kakaotalk").authority("gift").encodedQuery(s).build();
        A.checkNotNullExpressionValue(uri0, "build(...)");
        super(uri0, null);
        this.b = s;
    }

    public final String component1() {
        return this.b;
    }

    public final o copy(String s) {
        A.checkNotNullParameter(s, "schemeParameter");
        return new o(s);
    }

    public static o copy$default(o o0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = o0.b;
        }
        return o0.copy(s);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof o ? A.areEqual(this.b, ((o)object0).b) : false;
    }

    public final String getSchemeParameter() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode();
    }

    @Override
    public String toString() {
        return j0.r(new StringBuilder("Gift(schemeParameter="), this.b, ")");
    }
}

