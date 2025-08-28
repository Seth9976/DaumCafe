package net.daum.android.cafe.activity.cafe.home.base;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class a extends c {
    public static final int $stable;
    public final String a;

    public a(String s) {
        A.checkNotNullParameter(s, "userId");
        super(null);
        this.a = s;
    }

    public final String component1() {
        return this.a;
    }

    public final a copy(String s) {
        A.checkNotNullParameter(s, "userId");
        return new a(s);
    }

    public static a copy$default(a a0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = a0.a;
        }
        return a0.copy(s);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof a ? A.areEqual(this.a, ((a)object0).a) : false;
    }

    public final String getUserId() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return j0.r(new StringBuilder("UnblockSuccess(userId="), this.a, ")");
    }
}

