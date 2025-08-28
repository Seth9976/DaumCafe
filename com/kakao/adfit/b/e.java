package com.kakao.adfit.b;

import com.kakao.adfit.a.c;
import com.kakao.adfit.a.l;
import com.kakao.adfit.a.n;
import kotlin.jvm.internal.A;

public final class e {
    private final String a;
    private final String b;
    private final String c;
    private final d d;
    private final c e;
    private final l f;
    private final Long g;

    public e(String s, String s1, String s2, d a$d0, c c0, n n0) {
        A.checkNotNullParameter(s, "adUnitId");
        A.checkNotNullParameter(s1, "name");
        A.checkNotNullParameter(s2, "content");
        A.checkNotNullParameter(a$d0, "size");
        A.checkNotNullParameter(c0, "event");
        super();
        this.a = s;
        this.b = s1;
        this.c = s2;
        this.d = a$d0;
        this.e = c0;
        this.f = l.c.a(n0);
        this.g = n0 == null ? null : n0.b();
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.c;
    }

    public final c c() {
        return this.e;
    }

    public final String d() {
        return this.b;
    }

    public final Long e() {
        return this.g;
    }

    public final d f() {
        return this.d;
    }

    public final l g() {
        return this.f;
    }
}

