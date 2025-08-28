package com.kakao.adfit.a;

import kotlin.jvm.internal.s;

public final class l {
    public static final class a {
        private a() {
            super();
        }

        public a(s s0) {
            this();
        }

        public final l a(n n0) {
            if(n0 != null) {
                return (n0.f() != null || n0.e() != null ? n0 : null) == null ? null : new l(n0.f(), n0.e());
            }
            return null;
        }
    }

    private final Long a;
    private final Float b;
    public static final a c;

    static {
        l.c = new a(null);
    }

    public l(Long long0, Float float0) {
        super();
        this.a = long0;
        this.b = float0;
    }

    public final Float a() {
        return this.b;
    }

    public final Long b() {
        return this.a;
    }
}

