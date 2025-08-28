package com.kakao.adfit.b;

import com.kakao.adfit.a.e;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class a implements com.kakao.adfit.a.a {
    public static final class com.kakao.adfit.b.a.a {
        private com.kakao.adfit.b.a.a() {
            super();
        }

        public com.kakao.adfit.b.a.a(s s0) {
            this();
        }
    }

    public static final class b implements d {
        private final int a;
        private final int b;

        public b(int v, int v1) {
            super();
            this.a = v;
            this.b = v1;
        }

        public final int a() {
            return this.b;
        }

        public final int b() {
            return this.a;
        }
    }

    public static final class c implements d {
        private final int a;
        private final int b;
        private final int c;

        public c(int v, int v1, int v2) {
            super();
            this.a = v;
            this.b = v1;
            this.c = v2;
        }

        public final int a() {
            return this.b;
        }

        public final int b() {
            return this.c;
        }

        public final int c() {
            return this.a;
        }
    }

    public interface d {
    }

    private final String a;
    private final d b;
    private final e c;
    private final String d;
    public static final com.kakao.adfit.b.a.a e;
    private static final AtomicInteger f;

    static {
        a.e = new com.kakao.adfit.b.a.a(null);
        a.f = new AtomicInteger(1);
    }

    public a(String s, d a$d0, e e0) {
        A.checkNotNullParameter(s, "content");
        A.checkNotNullParameter(a$d0, "size");
        A.checkNotNullParameter(e0, "tracker");
        super();
        this.a = s;
        this.b = a$d0;
        this.c = e0;
        this.d = "BannerAd-" + a.f.getAndIncrement();
    }

    @Override  // com.kakao.adfit.a.a
    public e a() {
        return this.c;
    }

    public final String b() {
        return this.a;
    }

    public String c() {
        return this.d;
    }

    public final d d() {
        return this.b;
    }
}

