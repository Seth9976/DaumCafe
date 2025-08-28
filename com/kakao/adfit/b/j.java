package com.kakao.adfit.b;

import android.os.SystemClock;
import java.util.HashMap;
import kotlin.jvm.internal.A;

public final class j {
    public static final class a {
        private final e a;
        private final String b;
        private final long c;

        public a(e e0, long v) {
            A.checkNotNullParameter(e0, "ad");
            super();
            this.a = e0;
            this.b = e0.d();
            this.c = SystemClock.elapsedRealtime() + v;
        }

        public final e a() {
            return this.a;
        }

        public final String b() {
            return this.b;
        }

        public final boolean c() {
            if((this.a.c().f().b() || this.a.c().d().b() ? this.a : null) == null) {
                long v = SystemClock.elapsedRealtime();
                return this.c <= v;
            }
            return true;
        }
    }

    public static final j a;
    private static final HashMap b;

    static {
        j.a = new j();
        j.b = new HashMap();
    }

    private j() {
        super();
    }

    public final a a(String s) {
        A.checkNotNullParameter(s, "adUnitId");
        HashMap hashMap0 = j.b;
        a j$a0 = (a)hashMap0.get(s);
        if(j$a0 == null) {
            return null;
        }
        if(j$a0.c()) {
            hashMap0.remove(s);
            return null;
        }
        return j$a0;
    }

    public final void a(String s, e e0) {
        A.checkNotNullParameter(s, "adUnitId");
        if(e0 == null) {
            j.b.remove(s);
        }
        else {
            a j$a0 = (a)j.b.get(s);
            if(A.areEqual((j$a0 == null ? null : j$a0.a()), e0)) {
                j.b.remove(s);
            }
        }
    }

    public final void a(String s, e e0, long v) {
        A.checkNotNullParameter(s, "adUnitId");
        A.checkNotNullParameter(e0, "ad");
        a j$a0 = new a(e0, v);
        j.b.put(s, j$a0);
    }
}

