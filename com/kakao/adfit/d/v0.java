package com.kakao.adfit.d;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.kakao.adfit.common.volley.VolleyError;
import com.kakao.adfit.n.k;
import com.kakao.adfit.q.h.f;
import com.kakao.adfit.q.h.g;
import com.kakao.adfit.q.h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.IntRef;
import kotlin.jvm.internal.s;

public final class v0 {
    public static final class a {
        private a() {
            super();
        }

        public a(s s0) {
            this();
        }
    }

    static final class b {
        private final String a;
        private Bitmap b;

        public b(String s) {
            A.checkNotNullParameter(s, "url");
            super();
            this.a = s;
        }

        public final Bitmap a() {
            return this.b;
        }

        public final void a(Bitmap bitmap0) {
            this.b = bitmap0;
        }

        public final void a(h h0, c v0$c0) {
            public static final class com.kakao.adfit.d.v0.b.a implements k {
                private boolean b;
                final f c;
                final d d;
                final b e;

                public com.kakao.adfit.d.v0.b.a(f h$f0, d v0$d0, b v0$b0) {
                    this.c = h$f0;
                    this.d = v0$d0;
                    this.e = v0$b0;
                    super();
                }

                @Override  // com.kakao.adfit.n.k
                public void a() {
                    if(this.b()) {
                        return;
                    }
                    this.b = true;
                    this.c.a();
                    this.d.a(this.e.b());
                }

                public boolean b() {
                    return this.b;
                }
            }


            public static final class com.kakao.adfit.d.v0.b.b implements g {
                final b a;
                final d b;

                public com.kakao.adfit.d.v0.b.b(b v0$b0, d v0$d0) {
                    this.a = v0$b0;
                    this.b = v0$d0;
                    super();
                }

                @Override  // com.kakao.adfit.common.volley.g$a
                public void a(VolleyError volleyError0) {
                    A.checkNotNullParameter(volleyError0, "error");
                    Bitmap bitmap0 = this.a.a();
                    if(bitmap0 != null) {
                        this.b.a(this.a.b(), bitmap0);
                        return;
                    }
                    this.b.a(this.a.b(), volleyError0);
                }

                @Override  // com.kakao.adfit.q.h$g
                public void a(f h$f0, boolean z) {
                    A.checkNotNullParameter(h$f0, "response");
                    Bitmap bitmap0 = h$f0.b();
                    if(bitmap0 == null) {
                        return;
                    }
                    this.a.a(bitmap0);
                    this.b.a(this.a.b(), bitmap0);
                }
            }

            A.checkNotNullParameter(h0, "loader");
            A.checkNotNullParameter(v0$c0, "callback");
            Bitmap bitmap0 = this.b;
            if(bitmap0 != null) {
                v0$c0.a(this.a, bitmap0);
                return;
            }
            d v0$d0 = new d(v0$c0);
            com.kakao.adfit.d.v0.b.b v0$b$b0 = new com.kakao.adfit.d.v0.b.b(this, v0$d0);
            f h$f0 = h0.a(this.a, v0$b$b0);
            if(h$f0.b() == null) {
                com.kakao.adfit.d.v0.b.a v0$b$a0 = new com.kakao.adfit.d.v0.b.a(h$f0, v0$d0, this);
                v0$d0.a(this.a, v0$b$a0);
            }
        }

        public final String b() {
            return this.a;
        }

        public final boolean c() {
            return this.b != null;
        }
    }

    public interface c {
        public static abstract class com.kakao.adfit.d.v0.c.a {
            public static void a(c v0$c0, String s) {
                A.checkNotNullParameter(s, "url");
            }

            public static void a(c v0$c0, String s, k k0) {
                A.checkNotNullParameter(s, "url");
                A.checkNotNullParameter(k0, "loadingDisposer");
            }
        }

        void a(String arg1);

        void a(String arg1, Bitmap arg2);

        void a(String arg1, k arg2);

        void a(String arg1, Exception arg2);
    }

    static final class d implements c {
        private c a;
        private final long b;

        public d(c v0$c0) {
            A.checkNotNullParameter(v0$c0, "callback");
            super();
            this.a = v0$c0;
            this.b = SystemClock.elapsedRealtime();
        }

        @Override  // com.kakao.adfit.d.v0$c
        public void a(String s) {
            A.checkNotNullParameter(s, "url");
            c v0$c0 = this.a;
            if(v0$c0 != null) {
                this.a = null;
                v0$c0.a(s);
            }
        }

        @Override  // com.kakao.adfit.d.v0$c
        public void a(String s, Bitmap bitmap0) {
            A.checkNotNullParameter(s, "url");
            A.checkNotNullParameter(bitmap0, "image");
            c v0$c0 = this.a;
            if(v0$c0 != null) {
                this.a = null;
                v0$c0.a(s, bitmap0);
            }
        }

        @Override  // com.kakao.adfit.d.v0$c
        public void a(String s, k k0) {
            A.checkNotNullParameter(s, "url");
            A.checkNotNullParameter(k0, "loadingDisposer");
            c v0$c0 = this.a;
            if(v0$c0 != null) {
                v0$c0.a(s, k0);
            }
        }

        @Override  // com.kakao.adfit.d.v0$c
        public void a(String s, Exception exception0) {
            A.checkNotNullParameter(s, "url");
            A.checkNotNullParameter(exception0, "e");
            c v0$c0 = this.a;
            if(v0$c0 != null) {
                this.a = null;
                v0$c0.a(s, exception0);
            }
        }
    }

    public interface e {
        public static abstract class com.kakao.adfit.d.v0.e.a {
            public static void a(e v0$e0) {
            }

            public static void a(e v0$e0, k k0) {
                A.checkNotNullParameter(k0, "preparingDisposer");
            }
        }

        void a();

        void a(k arg1);

        void b();

        void c();
    }

    static final class com.kakao.adfit.d.v0.f implements e {
        private e a;
        private final long b;

        public com.kakao.adfit.d.v0.f(e v0$e0) {
            A.checkNotNullParameter(v0$e0, "callback");
            super();
            this.a = v0$e0;
            this.b = SystemClock.elapsedRealtime();
        }

        @Override  // com.kakao.adfit.d.v0$e
        public void a() {
            e v0$e0 = this.a;
            if(v0$e0 != null) {
                this.a = null;
                v0$e0.a();
            }
        }

        @Override  // com.kakao.adfit.d.v0$e
        public void a(k k0) {
            A.checkNotNullParameter(k0, "preparingDisposer");
            e v0$e0 = this.a;
            if(v0$e0 != null) {
                v0$e0.a(k0);
            }
        }

        @Override  // com.kakao.adfit.d.v0$e
        public void b() {
            e v0$e0 = this.a;
            if(v0$e0 != null) {
                this.a = null;
                v0$e0.b();
            }
        }

        @Override  // com.kakao.adfit.d.v0$e
        public void c() {
            e v0$e0 = this.a;
            if(v0$e0 != null) {
                this.a = null;
                v0$e0.c();
            }
        }
    }

    private final String a;
    private final Map b;
    private final h c;
    public static final a d;

    static {
        v0.d = new a(null);
    }

    public v0(Context context0, x0 x00) {
        A.checkNotNullParameter(context0, "context");
        String s;
        A.checkNotNullParameter(x00, "nativeAd");
        com.kakao.adfit.d.x0.d x0$d0 = x00.m();
        if(x0$d0 instanceof com.kakao.adfit.d.x0.b) {
            s = ((com.kakao.adfit.d.x0.b)x00.m()).b();
        }
        else if(x0$d0 instanceof com.kakao.adfit.d.x0.f) {
            com.kakao.adfit.d.x0.b x0$b0 = ((com.kakao.adfit.d.x0.f)x00.m()).b();
            s = x0$b0 == null ? null : x0$b0.b();
        }
        else {
            s = null;
        }
        this(context0, s, x00);
    }

    public v0(Context context0, String s) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "url");
        HashMap hashMap0 = new HashMap();
        hashMap0.put(s, new b(s));
        this(context0, null, hashMap0);
    }

    private v0(Context context0, String s, x0 x00) {
        HashMap hashMap0 = new HashMap();
        if(s != null) {
            hashMap0.put(s, new b(s));
        }
        com.kakao.adfit.d.x0.b x0$b0 = x00.p();
        String s1 = null;
        String s2 = x0$b0 == null ? null : x0$b0.b();
        if(s2 != null) {
            hashMap0.put(s2, new b(s2));
        }
        com.kakao.adfit.d.x0.b x0$b1 = x00.a();
        if(x0$b1 != null) {
            s1 = x0$b1.b();
        }
        if(s1 != null) {
            hashMap0.put(s1, new b(s1));
        }
        this(context0, s, hashMap0);
    }

    private v0(Context context0, String s, Map map0) {
        super();
        this.a = s;
        this.b = map0;
        this.c = com.kakao.adfit.a.g.a(context0).a();
    }

    public v0(Context context0, List list0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(list0, "urls");
        HashMap hashMap0 = new HashMap();
        for(Object object0: list0) {
            String s = (String)object0;
            if(s != null) {
                hashMap0.put(s, new b(s));
            }
        }
        this(context0, null, hashMap0);
    }

    private static final void a(c v0$c0, String s) {
        A.checkNotNullParameter(v0$c0, "$callback");
        A.checkNotNullParameter(s, "$url");
        v0$c0.a(s, new RuntimeException("Image url is not initialized. [url = " + s + ']'));
    }

    public final Bitmap a(String s) {
        A.checkNotNullParameter(s, "url");
        b v0$b0 = (b)this.b.get(s);
        if(v0$b0 != null) {
            return v0$b0.a();
        }
        com.kakao.adfit.n.f.e(("Image url is not initialized. [url = " + s + ']'));
        return null;
    }

    public final void a(e v0$e0) {
        public static final class com.kakao.adfit.d.v0.g implements k {
            private boolean b;
            final ArrayList c;
            final com.kakao.adfit.d.v0.f d;

            public com.kakao.adfit.d.v0.g(ArrayList arrayList0, com.kakao.adfit.d.v0.f v0$f0) {
                this.c = arrayList0;
                this.d = v0$f0;
                super();
            }

            @Override  // com.kakao.adfit.n.k
            public void a() {
                if(this.b()) {
                    return;
                }
                this.b = true;
                for(Object object0: this.c) {
                    ((k)object0).a();
                }
                this.d.b();
            }

            public boolean b() {
                return this.b;
            }
        }


        public static final class com.kakao.adfit.d.v0.h implements c {
            final ArrayList a;
            final v0 b;
            final com.kakao.adfit.d.v0.f c;
            final Ref.IntRef d;

            public com.kakao.adfit.d.v0.h(ArrayList arrayList0, v0 v00, com.kakao.adfit.d.v0.f v0$f0, Ref.IntRef ref$IntRef0) {
                this.a = arrayList0;
                this.b = v00;
                this.c = v0$f0;
                this.d = ref$IntRef0;
                super();
            }

            private final void a() {
                int v = this.d.element - 1;
                this.d.element = v;
                if(v == 0) {
                    if(this.b.a()) {
                        this.c.a();
                        return;
                    }
                    this.c.c();
                }
            }

            @Override  // com.kakao.adfit.d.v0$c
            public void a(String s) {
                A.checkNotNullParameter(s, "url");
            }

            @Override  // com.kakao.adfit.d.v0$c
            public void a(String s, Bitmap bitmap0) {
                A.checkNotNullParameter(s, "url");
                A.checkNotNullParameter(bitmap0, "image");
                this.a();
            }

            @Override  // com.kakao.adfit.d.v0$c
            public void a(String s, k k0) {
                A.checkNotNullParameter(s, "url");
                A.checkNotNullParameter(k0, "loadingDisposer");
                this.a.add(k0);
            }

            @Override  // com.kakao.adfit.d.v0$c
            public void a(String s, Exception exception0) {
                A.checkNotNullParameter(s, "url");
                A.checkNotNullParameter(exception0, "e");
                if(A.areEqual(s, this.b.a)) {
                    this.c.c();
                    return;
                }
                this.a();
            }
        }

        A.checkNotNullParameter(v0$e0, "callback");
        if(this.b()) {
            v0$e0.a();
            return;
        }
        com.kakao.adfit.d.v0.f v0$f0 = new com.kakao.adfit.d.v0.f(v0$e0);
        Ref.IntRef ref$IntRef0 = new Ref.IntRef();
        ref$IntRef0.element = this.b.size();
        ArrayList arrayList0 = new ArrayList(ref$IntRef0.element);
        com.kakao.adfit.d.v0.h v0$h0 = new com.kakao.adfit.d.v0.h(arrayList0, this, v0$f0, ref$IntRef0);
        for(Object object0: this.b.entrySet()) {
            b v0$b0 = (b)((Map.Entry)object0).getValue();
            A.checkNotNullExpressionValue(this.c, "loader");
            v0$b0.a(this.c, v0$h0);
        }
        if(ref$IntRef0.element > 0) {
            v0$f0.a(new com.kakao.adfit.d.v0.g(arrayList0, v0$f0));
        }
    }

    public final void a(String s, c v0$c0) {
        A.checkNotNullParameter(s, "url");
        A.checkNotNullParameter(v0$c0, "callback");
        b v0$b0 = (b)this.b.get(s);
        if(v0$b0 != null) {
            A.checkNotNullExpressionValue(this.c, "loader");
            v0$b0.a(this.c, v0$c0);
            return;
        }
        new Handler(Looper.getMainLooper()).post(new Bd.e(26, v0$c0, s));
    }

    public final boolean a() {
        b v0$b0 = (b)this.b.get(this.a);
        return v0$b0 == null || v0$b0.c() ? 1 : 0;
    }

    public final boolean b() {
        Collection collection0 = this.b.values();
        if(!(collection0 instanceof Collection) || !collection0.isEmpty()) {
            for(Object object0: collection0) {
                if(!((b)object0).c()) {
                    return false;
                }
                if(false) {
                    break;
                }
            }
        }
        return true;
    }
}

