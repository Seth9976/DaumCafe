package com.kakao.adfit.o;

import androidx.compose.animation.j0;
import java.util.List;
import kotlin.jvm.internal.A;

public final class e {
    public static final class a {
        private String a;
        private List b;
        private List c;
        private String d;

        public a() {
            super();
        }

        public final a a(String s) {
            this.a = s;
            return this;
        }

        public final a a(List list0) {
            this.b = list0;
            return this;
        }

        public final e a() {
            return new e(this.a, this.b, this.c, this.d);
        }

        public final a b(String s) {
            this.d = s;
            return this;
        }

        public final a b(List list0) {
            this.c = list0;
            return this;
        }
    }

    private final String a;
    private final List b;
    private final List c;
    private final String d;

    public e(String s, List list0, List list1, String s1) {
        super();
        this.a = s;
        this.b = list0;
        this.c = list1;
        this.d = s1;
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.d;
    }

    public final List c() {
        return this.b;
    }

    public final List d() {
        return this.c;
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
        if(!A.areEqual(this.b, ((e)object0).b)) {
            return false;
        }
        return A.areEqual(this.c, ((e)object0).c) ? A.areEqual(this.d, ((e)object0).d) : false;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.a == null ? 0 : this.a.hashCode();
        int v2 = this.b == null ? 0 : this.b.hashCode();
        int v3 = this.c == null ? 0 : this.c.hashCode();
        String s = this.d;
        if(s != null) {
            v = s.hashCode();
        }
        return ((v1 * 0x1F + v2) * 0x1F + v3) * 0x1F + v;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("VastModel(duration=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", mediaFiles=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", trackings=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", errorUrl=");
        return j0.q(stringBuilder0, this.d, ')');
    }
}

