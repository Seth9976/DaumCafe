package com.kakao.adfit.n;

import android.os.SystemClock;
import kotlin.jvm.internal.Lambda;
import kotlin.l;
import kotlin.n;

public interface d0 {
    public static final class a {
        static final class com.kakao.adfit.n.d0.a.a extends Lambda implements U7.a {
            public static final com.kakao.adfit.n.d0.a.a a;

            static {
                com.kakao.adfit.n.d0.a.a.a = new com.kakao.adfit.n.d0.a.a();
            }

            public com.kakao.adfit.n.d0.a.a() {
                super(0);
            }

            public final b a() {
                return new b();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.a();
            }
        }

        static final a a;
        private static final l b;

        static {
            a.a = new a();
            a.b = n.lazy(com.kakao.adfit.n.d0.a.a.a);
        }

        private a() {
            super();
        }

        public final d0 a() {
            return c.b;
        }

        public final d0 b() {
            return d.b;
        }
    }

    public static final class b implements d0 {
        private long b;

        public b() {
            super();
        }

        @Override  // com.kakao.adfit.n.d0
        public long a() {
            return this.b;
        }
    }

    public static final class c implements d0 {
        public static final c b;

        static {
            c.b = new c();
        }

        private c() {
            super();
        }

        @Override  // com.kakao.adfit.n.d0
        public long a() {
            return System.currentTimeMillis();
        }
    }

    public static final class d implements d0 {
        public static final d b;

        static {
            d.b = new d();
        }

        private d() {
            super();
        }

        @Override  // com.kakao.adfit.n.d0
        public long a() {
            return SystemClock.elapsedRealtime();
        }
    }

    public static final a a;

    static {
        d0.a = a.a;
    }

    long a();
}

