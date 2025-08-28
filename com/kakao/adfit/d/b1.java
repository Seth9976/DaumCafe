package com.kakao.adfit.d;

import android.os.SystemClock;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.A;

public final class b1 {
    public static final class a {
        private final String a;
        private final List b;
        private final String c;
        private final long d;

        public a(String s, String s1, List list0, long v) {
            A.checkNotNullParameter(s, "adUnitId");
            A.checkNotNullParameter(s1, "responseId");
            A.checkNotNullParameter(list0, "ads");
            super();
            this.a = s1;
            this.b = list0;
            this.c = "NativeAds(" + s + '/' + s1 + ')';
            this.d = SystemClock.elapsedRealtime() + v;
        }

        public final List a() {
            return this.b;
        }

        public final String b() {
            return this.c;
        }

        public final String c() {
            return this.a;
        }

        public final boolean d() {
            Object object0 = null;
            for(Object object1: this.b) {
                if(((x0)object1).i().f().b() || ((x0)object1).i().d().b()) {
                    object0 = object1;
                    break;
                }
            }
            if(object0 == null) {
                long v = SystemClock.elapsedRealtime();
                return this.d <= v;
            }
            return true;
        }
    }

    public static final b1 a;
    private static final HashMap b;

    static {
        b1.a = new b1();
        b1.b = new HashMap();
    }

    private b1() {
        super();
    }

    public final a a(String s) {
        A.checkNotNullParameter(s, "adUnitId");
        HashMap hashMap0 = b1.b;
        a b1$a0 = (a)hashMap0.get(s);
        if(b1$a0 == null) {
            return null;
        }
        if(b1$a0.d()) {
            hashMap0.remove(s);
            return null;
        }
        return b1$a0;
    }

    public final void a(String s, String s1) {
        A.checkNotNullParameter(s, "adUnitId");
        if(s1 == null) {
            b1.b.remove(s);
        }
        else {
            a b1$a0 = (a)b1.b.get(s);
            if(A.areEqual((b1$a0 == null ? null : b1$a0.c()), s1)) {
                b1.b.remove(s);
            }
        }
    }

    public final void a(String s, String s1, List list0, long v) {
        A.checkNotNullParameter(s, "adUnitId");
        A.checkNotNullParameter(s1, "responseId");
        A.checkNotNullParameter(list0, "ads");
        a b1$a0 = new a(s, s1, list0, v);
        b1.b.put(s, b1$a0);
    }
}

