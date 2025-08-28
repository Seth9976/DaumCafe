package com.kakao.adfit.o;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class d {
    public static final class a {
        private int a;
        private int b;
        private int c;
        private String d;

        public a() {
            super();
        }

        public final a a(int v) {
            this.c = v;
            return this;
        }

        public final a a(String s) {
            this.d = s;
            return this;
        }

        public final d a() {
            return new d(this.a, this.b, this.c, this.d);
        }

        public final a b(int v) {
            this.b = v;
            return this;
        }

        public final a c(int v) {
            this.a = v;
            return this;
        }
    }

    private final int a;
    private final int b;
    private final int c;
    private final String d;

    public d(int v, int v1, int v2, String s) {
        super();
        this.a = v;
        this.b = v1;
        this.c = v2;
        this.d = s;
    }

    public final int a() {
        return this.c;
    }

    public final int b() {
        return this.b;
    }

    public final String c() {
        return this.d;
    }

    public final int d() {
        return this.a;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof d)) {
            return false;
        }
        if(this.a != ((d)object0).a) {
            return false;
        }
        if(this.b != ((d)object0).b) {
            return false;
        }
        return this.c == ((d)object0).c ? A.areEqual(this.d, ((d)object0).d) : false;
    }

    @Override
    public int hashCode() {
        int v = j0.c(this.c, j0.c(this.b, this.a * 0x1F, 0x1F), 0x1F);
        return this.d == null ? v : v + this.d.hashCode();
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("VastMediaFile(width=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", height=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", bitrate=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", url=");
        return j0.q(stringBuilder0, this.d, ')');
    }
}

