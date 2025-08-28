package net.daum.android.cafe.activity.cafe;

import B.e;
import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class f0 extends A0 {
    public static final int $stable;
    public final String a;
    public final String b;
    public final int c;

    public f0(String s, String s1, int v) {
        A.checkNotNullParameter(s, "fldId");
        A.checkNotNullParameter(s1, "title");
        super(null);
        this.a = s;
        this.b = s1;
        this.c = v;
    }

    public final String component1() {
        return this.a;
    }

    public final String component2() {
        return this.b;
    }

    public final int component3() {
        return this.c;
    }

    public final f0 copy(String s, String s1, int v) {
        A.checkNotNullParameter(s, "fldId");
        A.checkNotNullParameter(s1, "title");
        return new f0(s, s1, v);
    }

    public static f0 copy$default(f0 f00, String s, String s1, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            s = f00.a;
        }
        if((v1 & 2) != 0) {
            s1 = f00.b;
        }
        if((v1 & 4) != 0) {
            v = f00.c;
        }
        return f00.copy(s, s1, v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof f0)) {
            return false;
        }
        if(!A.areEqual(this.a, ((f0)object0).a)) {
            return false;
        }
        return A.areEqual(this.b, ((f0)object0).b) ? this.c == ((f0)object0).c : false;
    }

    public final int getArticleId() {
        return this.c;
    }

    public final String getFldId() {
        return this.a;
    }

    public final String getTitle() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.c + j0.e(this.a.hashCode() * 0x1F, 0x1F, this.b);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("GoApplyDetail(fldId=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", title=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", articleId=");
        return e.l(this.c, ")", stringBuilder0);
    }
}

