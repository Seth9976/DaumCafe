package com.kakao.adfit.j;

import kotlin.jvm.internal.s;

public abstract class j {
    public static final class a {
        private a() {
            super();
        }

        public a(s s0) {
            this();
        }

        public static j a(a j$a0, int v, int v1, Object object0) {
            if((v1 & 1) != 0) {
                v = -1;
            }
            return j$a0.a(v);
        }

        public final j a(int v) {
            return new c(v);
        }

        public final j b(int v) {
            return v == 200 ? h.d : new i(v);
        }
    }

    private final boolean a;
    private final int b;
    public static final a c;

    static {
        j.c = new a(null);
    }

    private j(boolean z, int v) {
        super();
        this.a = z;
        this.b = v;
    }

    public j(boolean z, int v, s s0) {
        this(z, v);
    }

    public final int a() {
        return this.b;
    }

    public final boolean b() {
        return this.a;
    }
}

