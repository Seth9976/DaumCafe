package com.kakao.adfit.common.volley;

import java.util.Collections;
import java.util.List;
import java.util.Map;

public interface a {
    public static class com.kakao.adfit.common.volley.a.a {
        public byte[] a;
        public String b;
        public long c;
        public long d;
        public long e;
        public long f;
        public Map g;
        public List h;

        public com.kakao.adfit.common.volley.a.a() {
            super();
            this.g = Collections.emptyMap();
        }

        public boolean a() {
            return this.a(System.currentTimeMillis());
        }

        public boolean a(long v) {
            return this.e < v;
        }

        public boolean b(long v) {
            return this.f < v;
        }
    }

    com.kakao.adfit.common.volley.a.a a(String arg1);

    void a();

    void a(String arg1, com.kakao.adfit.common.volley.a.a arg2);

    void a(String arg1, boolean arg2);
}

