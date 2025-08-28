package com.kakao.adfit.n;

import U7.l;
import android.content.Context;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public final class q {
    public static final q a;
    private static String b;
    private static Long c;
    private static String d;
    private static String e;

    static {
        q.a = new q();
    }

    private q() {
        super();
    }

    public final void a() {
        q.b = null;
        q.c = null;
        q.d = null;
        q.e = null;
    }

    public final void a(Context context0, String s) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "accountId");
        a0.a.b(context0);
        q.e = s;
    }

    public final void a(Context context0, String s, long v) {
        static final class a extends Lambda implements l {
            final q a;
            final String b;
            final long c;

            public a(q q0, String s, long v) {
                this.a = q0;
                this.b = s;
                this.c = v;
                super(1);
            }

            public final void a(n n0) {
                A.checkNotNullParameter(n0, "response");
                if(A.areEqual(this.a.c(), this.b)) {
                    Long long0 = this.a.d();
                    if(long0 != null && ((long)long0) == this.c) {
                        q.d = n0.a();
                    }
                }
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.a(((n)object0));
                return L.INSTANCE;
            }
        }


        static final class b extends Lambda implements l {
            public static final b a;

            static {
                b.a = new b();
            }

            public b() {
                super(1);
            }

            public final void a(String s) {
                f.b(("Failed to get eacid: " + s));
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.a(((String)object0));
                return L.INSTANCE;
            }
        }

        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "appKey");
        if(A.areEqual(q.b, s) && (q.c != null && ((long)q.c) == v)) {
            return;
        }
        a0.a.b(context0);
        q.b = s;
        q.c = v;
        q.d = null;
        new m(context0).a(s, String.valueOf(v), new a(this, s, v), b.a);
    }

    public final String b() {
        return q.e;
    }

    public final String c() {
        return q.b;
    }

    public final Long d() {
        return q.c;
    }

    public final String e() {
        return q.d;
    }
}

