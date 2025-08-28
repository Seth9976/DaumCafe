package net.daum.android.cafe.activity.popular.adapter;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class e implements j {
    public static final int $stable;
    public final String a;
    public final String b;
    public final int c;

    public e(String s, String s1, int v) {
        A.checkNotNullParameter(s, "categoryType");
        A.checkNotNullParameter(s1, "categoryId");
        super();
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

    public final e copy(String s, String s1, int v) {
        A.checkNotNullParameter(s, "categoryType");
        A.checkNotNullParameter(s1, "categoryId");
        return new e(s, s1, v);
    }

    public static e copy$default(e e0, String s, String s1, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            s = e0.a;
        }
        if((v1 & 2) != 0) {
            s1 = e0.b;
        }
        if((v1 & 4) != 0) {
            v = e0.c;
        }
        return e0.copy(s, s1, v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof e)) {
            return false;
        }
        if(!A.areEqual(this.a, ((e)object0).a)) {
            return false;
        }
        return A.areEqual(this.b, ((e)object0).b) ? this.c == ((e)object0).c : false;
    }

    public final String getCategoryId() {
        return this.b;
    }

    public final int getCategoryPage() {
        return this.c;
    }

    public final String getCategoryType() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.c + j0.e(this.a.hashCode() * 0x1F, 0x1F, this.b);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("LoadList(categoryType=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", categoryId=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", categoryPage=");
        return B.e.l(this.c, ")", stringBuilder0);
    }
}

