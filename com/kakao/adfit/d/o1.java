package com.kakao.adfit.d;

import java.util.HashMap;
import kotlin.jvm.internal.A;

public final class o1 {
    public static final class a {
        private i1 a;
        private i1 b;

        public a() {
            super();
        }

        public final i1 a() {
            return this.a;
        }

        public final void a(i1 i10) {
            this.a = i10;
        }

        public final i1 b() {
            return this.b;
        }

        public final void b(i1 i10) {
            this.b = i10;
        }
    }

    public static final o1 a;
    private static final HashMap b;

    static {
        o1.a = new o1();
        o1.b = new HashMap();
    }

    private o1() {
        super();
    }

    public final i1 a(String s) {
        A.checkNotNullParameter(s, "adUnitId");
        a o1$a0 = (a)o1.b.get(s);
        return o1$a0 == null ? null : o1$a0.a();
    }

    public final void a(String s, i1 i10) {
        A.checkNotNullParameter(s, "adUnitId");
        A.checkNotNullParameter(i10, "nativeAd");
        HashMap hashMap0 = o1.b;
        Object object0 = hashMap0.get(s);
        if(object0 == null) {
            object0 = new a();
            hashMap0.put(s, object0);
        }
        ((a)object0).a(i10);
    }

    public final void a(String s, String s1) {
        A.checkNotNullParameter(s, "adUnitId");
        a o1$a0 = (a)o1.b.get(s);
        if(o1$a0 == null) {
            return;
        }
        if(s1 != null) {
            i1 i10 = o1$a0.a();
            if(!A.areEqual((i10 == null ? null : i10.w()), s1)) {
                return;
            }
        }
        o1$a0.a(null);
    }

    public final i1 b(String s) {
        A.checkNotNullParameter(s, "adUnitId");
        a o1$a0 = (a)o1.b.get(s);
        return o1$a0 == null ? null : o1$a0.b();
    }

    public final void b(String s, i1 i10) {
        A.checkNotNullParameter(s, "adUnitId");
        A.checkNotNullParameter(i10, "nativeAd");
        HashMap hashMap0 = o1.b;
        Object object0 = hashMap0.get(s);
        if(object0 == null) {
            object0 = new a();
            hashMap0.put(s, object0);
        }
        ((a)object0).b(i10);
    }
}

