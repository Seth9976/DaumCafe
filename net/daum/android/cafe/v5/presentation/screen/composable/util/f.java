package net.daum.android.cafe.v5.presentation.screen.composable.util;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class f extends k {
    public static final int $stable;
    public final String a;

    public f() {
        this(null, 1, null);
    }

    public f(String s) {
        A.checkNotNullParameter(s, "query");
        super(null);
        this.a = s;
    }

    public f(String s, int v, s s1) {
        if((v & 1) != 0) {
            s = "";
        }
        this(s);
    }

    public final String component1() {
        return this.a;
    }

    public final f copy(String s) {
        A.checkNotNullParameter(s, "query");
        return new f(s);
    }

    public static f copy$default(f f0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = f0.a;
        }
        return f0.copy(s);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof f ? A.areEqual(this.a, ((f)object0).a) : false;
    }

    public final String getQuery() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return j0.r(new StringBuilder("Search(query="), this.a, ")");
    }
}

