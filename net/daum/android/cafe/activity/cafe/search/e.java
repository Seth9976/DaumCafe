package net.daum.android.cafe.activity.cafe.search;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class e {
    public static final int $stable;
    public static final d Companion;
    public final String a;
    public final String b;
    public boolean c;

    static {
        e.Companion = new d(null);
        e.$stable = 8;
    }

    public e(String s, String s1) {
        A.checkNotNullParameter(s, "fldId");
        A.checkNotNullParameter(s1, "fldName");
        super();
        this.a = s;
        this.b = s1;
        this.c = true;
    }

    public final String component1() {
        return this.a;
    }

    public final String component2() {
        return this.b;
    }

    public final e copy(String s, String s1) {
        A.checkNotNullParameter(s, "fldId");
        A.checkNotNullParameter(s1, "fldName");
        return new e(s, s1);
    }

    public static e copy$default(e e0, String s, String s1, int v, Object object0) {
        if((v & 1) != 0) {
            s = e0.a;
        }
        if((v & 2) != 0) {
            s1 = e0.b;
        }
        return e0.copy(s, s1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof e)) {
            return false;
        }
        return A.areEqual(this.a, ((e)object0).a) ? A.areEqual(this.b, ((e)object0).b) : false;
    }

    public final String getFldId() {
        return this.a;
    }

    public final String getFldName() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    public final boolean isChecked() {
        return this.c;
    }

    public final void setChecked(boolean z) {
        this.c = z;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("SearchContentsBoard(fldId=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", fldName=");
        return j0.r(stringBuilder0, this.b, ")");
    }
}

