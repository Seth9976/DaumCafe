package com.kakao.adfit.d;

import U7.p;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.N;
import org.json.JSONObject;

public abstract class q0 implements z {
    static final class a implements com.kakao.adfit.d.z.a {
        private final Context a;
        private final U7.a b;
        private final p c;
        private l0 d;
        private Drawable e;
        private final int f;
        private final int g;
        private final String h;
        private final String i;
        private final String j;
        private final String k;
        private final int l;
        private final String m;
        private final v0 n;
        private final f o;
        private final f p;
        private final f q;

        public a(Context context0, p0 p00, b p0$b0, U7.a a0, p p0) {
            A.checkNotNullParameter(context0, "context");
            int v;
            String s2;
            A.checkNotNullParameter(p00, "multiAd");
            A.checkNotNullParameter(p0$b0, "item");
            A.checkNotNullParameter(a0, "onItemViewStateChanged");
            A.checkNotNullParameter(p0, "onItemClick");
            super();
            this.a = context0;
            this.b = a0;
            this.c = p0;
            this.d = l0.a;
            this.f = p0$b0.d().d();
            this.g = p0$b0.d().a();
            String s = p0$b0.g();
            String s1 = "";
            if(s == null) {
                s2 = "";
            }
            else {
                s2 = N.replace$default(s, " ", " ", false, 4, null);
                if(s2 == null) {
                    s2 = "";
                }
            }
            this.h = s2;
            this.i = p0$b0.f() == null ? "" : p0$b0.f();
            this.j = p0$b0.b() == null ? "" : p0$b0.b();
            k r0$k0 = p0$b0.a();
            if(r0$k0 != null) {
                String s3 = r0$k0.c();
                if(s3 != null) {
                    s1 = s3;
                }
            }
            this.k = s1;
            k r0$k1 = p0$b0.a();
            if(r0$k1 == null) {
                v = -1;
            }
            else {
                JSONObject jSONObject0 = r0$k1.a();
                if(jSONObject0 == null) {
                    v = -1;
                }
                else {
                    String s4 = jSONObject0.optString("color");
                    if(s4 == null) {
                        v = -1;
                    }
                    else {
                        Integer integer0 = this.a(s4);
                        v = integer0 == null ? -1 : ((int)integer0);
                    }
                }
            }
            this.l = v;
            this.m = p0$b0.d().c();
            this.n = p00.c();
            this.o = p0$b0.e();
            this.p = p0$b0.d().b();
            k r0$k2 = p0$b0.a();
            this.q = r0$k2 == null ? null : r0$k2.b();
        }

        private final Integer a(String s) {
            try {
                return Color.parseColor(s);
            }
            catch(Exception unused_ex) {
                return null;
            }
        }

        @Override  // com.kakao.adfit.d.z$a
        public l0 a() {
            return this.d;
        }

        @Override  // com.kakao.adfit.d.z$a
        public void a(int v) {
            this.c.invoke(v, (this.p == null ? this.o : this.p));
        }

        @Override  // com.kakao.adfit.d.z$a
        public String b() {
            return this.k;
        }

        @Override  // com.kakao.adfit.d.z$a
        public void b(int v) {
            this.c.invoke(v, (this.q == null ? this.o : this.q));
        }

        @Override  // com.kakao.adfit.d.z$a
        public void c(int v) {
            this.c.invoke(v, this.o);
        }

        @Override  // com.kakao.adfit.d.z$a
        public int d() {
            return this.l;
        }

        @Override  // com.kakao.adfit.d.z$a
        public void g() {
            public static final class com.kakao.adfit.d.q0.a.a implements c {
                final a a;

                public com.kakao.adfit.d.q0.a.a(a q0$a0, a q0$a1, a q0$a2) {
                    this.a = q0$a0;
                    super();
                }

                @Override  // com.kakao.adfit.d.v0$c
                public void a(String s) {
                    com.kakao.adfit.d.v0.c.a.a(this, s);
                }

                @Override  // com.kakao.adfit.d.v0$c
                public void a(String s, Bitmap bitmap0) {
                    A.checkNotNullParameter(s, "url");
                    A.checkNotNullParameter(bitmap0, "image");
                    BitmapDrawable bitmapDrawable0 = new BitmapDrawable(this.a.a.getResources(), bitmap0);
                    this.a.e = bitmapDrawable0;
                    this.a.d = l0.c;
                    if(this.a.a() != l0.a) {
                        this.a.b.invoke();
                    }
                }

                @Override  // com.kakao.adfit.d.v0$c
                public void a(String s, com.kakao.adfit.n.k k0) {
                    A.checkNotNullParameter(s, "url");
                    A.checkNotNullParameter(k0, "loadingDisposer");
                    this.a.d = l0.b;
                    this.a.b.invoke();
                }

                @Override  // com.kakao.adfit.d.v0$c
                public void a(String s, Exception exception0) {
                    A.checkNotNullParameter(s, "url");
                    A.checkNotNullParameter(exception0, "e");
                    if(this.a.l() == null) {
                        this.a.d = l0.d;
                        if(this.a.a() != l0.a) {
                            this.a.b.invoke();
                        }
                    }
                }
            }

            if(this.l() == null && this.a() != l0.b) {
                com.kakao.adfit.d.q0.a.a q0$a$a0 = new com.kakao.adfit.d.q0.a.a(this, this, this);
                this.n.a(this.m, q0$a$a0);
            }
        }

        @Override  // com.kakao.adfit.d.z$a
        public String h() {
            return this.j;
        }

        @Override  // com.kakao.adfit.d.z$a
        public String j() {
            return this.h;
        }

        @Override  // com.kakao.adfit.d.t
        public Drawable l() {
            return this.e;
        }

        @Override  // com.kakao.adfit.d.z$a
        public String m() {
            return this.i;
        }
    }

    private final Context a;
    private final y b;
    private final p0 c;
    private final List d;

    public q0(Context context0, y y0, p0 p00) {
        final class com.kakao.adfit.d.q0.b extends FunctionReferenceImpl implements p {
            public com.kakao.adfit.d.q0.b(Object object0) {
                super(2, object0, q0.class, "onExpandableAdClick", "onExpandableAdClick(ILcom/kakao/adfit/ads/na/NativeAd$Link;)V", 0);
            }

            public final void a(int v, f r0$f0) {
                A.checkNotNullParameter(r0$f0, "p1");
                q0.a(((q0)this.receiver), v, r0$f0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.a(((Number)object0).intValue(), ((f)object1));
                return L.INSTANCE;
            }
        }


        final class com.kakao.adfit.d.q0.c extends FunctionReferenceImpl implements U7.a {
            public com.kakao.adfit.d.q0.c(Object object0) {
                super(0, object0, y.class, "updateMultiAdImage", "updateMultiAdImage()V", 0);
            }

            public final void a() {
                ((y)this.receiver).c();
            }

            @Override  // U7.a
            public Object invoke() {
                this.a();
                return L.INSTANCE;
            }
        }

        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(y0, "view");
        A.checkNotNullParameter(p00, "multiAd");
        super();
        this.a = context0;
        this.b = y0;
        this.c = p00;
        com.kakao.adfit.d.q0.c q0$c0 = new com.kakao.adfit.d.q0.c(y0);
        com.kakao.adfit.d.q0.b q0$b0 = new com.kakao.adfit.d.q0.b(this);
        List list0 = p00.d();
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        for(Object object0: list0) {
            a q0$a0 = new a(this.a, this.c, ((b)object0), q0$c0, q0$b0);
            q0$a0.g();
            arrayList0.add(q0$a0);
        }
        this.d = arrayList0;
    }

    private final void a(int v, f r0$f0) {
        if(this.b.getCurrentItemPosition() != v) {
            this.b.setCurrentItemPosition(v);
            return;
        }
        this.a(r0$f0);
    }

    public static final void a(q0 q00, int v, f r0$f0) {
        q00.a(v, r0$f0);
    }

    public abstract void a(f arg1);

    public abstract void c();

    @Override  // com.kakao.adfit.d.z
    public void k() {
    }

    @Override  // com.kakao.adfit.d.r
    public void n() {
    }

    @Override  // com.kakao.adfit.d.r
    public void p() {
        this.c();
    }

    @Override  // com.kakao.adfit.d.z
    public final List q() {
        return this.d;
    }

    @Override  // com.kakao.adfit.d.r
    public void r() {
    }

    @Override  // com.kakao.adfit.d.z
    public void v() {
        int v = this.b.getCurrentItemPosition();
        if(v != this.b.getDraggingStartPosition()) {
            int v1 = this.b.a(v);
            com.kakao.adfit.d.z.a z$a0 = (com.kakao.adfit.d.z.a)s0.getOrNull(this.d, v1);
            if((z$a0 == null ? null : z$a0.a()) == l0.d) {
                z$a0.g();
            }
        }
    }

    @Override  // com.kakao.adfit.d.r
    public void x() {
    }
}

