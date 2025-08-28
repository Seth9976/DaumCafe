package com.kakao.adfit.d;

import android.os.SystemClock;
import java.util.HashMap;
import kotlin.jvm.internal.A;

public final class g {
    public static final class a {
        private final String a;
        private final c b;
        private final String c;
        private final long d;

        public a(String s, c c0, long v) {
            A.checkNotNullParameter(s, "responseId");
            A.checkNotNullParameter(c0, "ad");
            super();
            this.a = s;
            this.b = c0;
            this.c = c0.getName();
            this.d = SystemClock.elapsedRealtime() + v;
        }

        public final c a() {
            return this.b;
        }

        public final String b() {
            return this.c;
        }

        public final String c() {
            return this.a;
        }

        public final boolean d() {
            if((this.b.v().f().b() || this.b.v().d().b() ? this.b : null) == null) {
                long v = SystemClock.elapsedRealtime();
                return this.d <= v;
            }
            return true;
        }
    }

    public static final g a;
    private static final HashMap b;

    static {
        g.a = new g();
        g.b = new HashMap();
    }

    private g() {
        super();
    }

    public final a a(String s) {
        A.checkNotNullParameter(s, "adUnitId");
        HashMap hashMap0 = g.b;
        a g$a0 = (a)hashMap0.get(s);
        if(g$a0 == null) {
            return null;
        }
        if(g$a0.d()) {
            hashMap0.remove(s);
            return null;
        }
        return g$a0;
    }

    public final void a(String s, String s1) {
        A.checkNotNullParameter(s, "adUnitId");
        if(s1 == null) {
            g.b.remove(s);
        }
        else {
            a g$a0 = (a)g.b.get(s);
            if(A.areEqual((g$a0 == null ? null : g$a0.c()), s1)) {
                g.b.remove(s);
            }
        }
    }

    public final void a(String s, String s1, c c0, long v) {
        A.checkNotNullParameter(s, "adUnitId");
        A.checkNotNullParameter(s1, "responseId");
        A.checkNotNullParameter(c0, "ad");
        a g$a0 = new a(s1, c0, v);
        g.b.put(s, g$a0);
    }
}

