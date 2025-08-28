package com.kakao.adfit.d;

import U7.l;
import U7.q;
import android.graphics.Bitmap;
import com.kakao.adfit.a.h;
import com.kakao.adfit.a.j;
import com.kakao.adfit.a.n;
import com.kakao.adfit.ads.AdError;
import com.kakao.adfit.n.k;
import java.util.ArrayList;
import kotlin.L;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.IntRef;
import kotlin.jvm.internal.s;

public final class f {
    public interface a {
        void a();

        void a(int arg1, String arg2, n arg3);

        void a(b arg1, String arg2);
    }

    public static final class b {
        private final String a;
        private final r0 b;
        private final d c;
        private final n d;
        private final String e;
        private final boolean f;

        public b(String s, r0 r00, d d0, n n0, String s1, boolean z) {
            A.checkNotNullParameter(s, "id");
            A.checkNotNullParameter(r00, "nativeAd");
            A.checkNotNullParameter(d0, "imageAsset");
            A.checkNotNullParameter(s1, "rawString");
            super();
            this.a = s;
            this.b = r00;
            this.c = d0;
            this.d = n0;
            this.e = s1;
            this.f = z;
        }

        public final boolean a() {
            return this.f;
        }

        public final String b() {
            return this.a;
        }

        public final d c() {
            return this.c;
        }

        public final r0 d() {
            return this.b;
        }

        public final n e() {
            return this.d;
        }

        public final String f() {
            return this.e;
        }
    }

    private final String a;
    private final t0 b;
    private final boolean c;
    private final a1 d;
    private h e;
    private boolean f;

    public f(String s, t0 t00, boolean z) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(t00, "config");
        super();
        this.a = s;
        this.b = t00;
        this.c = z;
        this.d = new a1();
    }

    public f(String s, t0 t00, boolean z, int v, s s1) {
        if((v & 4) != 0) {
            z = false;
        }
        this(s, t00, z);
    }

    private final void a(h h0) {
        h h1 = this.e;
        if(h1 != null) {
            h1.a();
        }
        this.e = h0;
    }

    private final void a(a f$a0, int v, String s, n n0) {
        if(!this.f) {
            com.kakao.adfit.n.f.e((this.a + " loading is already finished, or not started"));
            return;
        }
        this.b();
        f$a0.a(v, s, n0);
    }

    private final void a(a f$a0, j j0) {
        r0 r00 = (r0)s0.first(j0.a());
        com.kakao.adfit.d.r0.d r0$d0 = r00.p();
        if(r0$d0 == null) {
            this.a(f$a0, AdError.INVALID_AD, "Unsupported Media type. [id = " + j0.c() + ']', j0.d());
            return;
        }
        if(this.c) {
            com.kakao.adfit.d.r0.h r0$h0 = r00.u();
            if(r0$h0 != null) {
                this.a(f$a0, j0, r0$h0);
                return;
            }
            com.kakao.adfit.d.r0.b r0$b0 = r00.k();
            if(r0$b0 != null) {
                this.a(f$a0, j0, r0$b0);
                return;
            }
        }
        this.a(f$a0, j0, r0$d0);
    }

    private final void a(a f$a0, j j0, com.kakao.adfit.d.r0.b r0$b0) {
        public static final class com.kakao.adfit.d.f.f implements c {
            final Ref.IntRef a;
            final v0 b;
            final com.kakao.adfit.d.r0.b c;
            final f d;
            final a e;
            final j f;

            public com.kakao.adfit.d.f.f(Ref.IntRef ref$IntRef0, v0 v00, com.kakao.adfit.d.r0.b r0$b0, f f0, a f$a0, j j0) {
                this.a = ref$IntRef0;
                this.b = v00;
                this.c = r0$b0;
                this.d = f0;
                this.e = f$a0;
                this.f = j0;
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
                int v = this.a.element - 1;
                this.a.element = v;
                if(v != 0) {
                    return;
                }
                Bitmap bitmap1 = this.b.a(this.c.a().c());
                Bitmap bitmap2 = this.b.a(this.c.c().c());
                com.kakao.adfit.d.r0.d r0$d0 = this.c.b();
                Bitmap bitmap3 = r0$d0 == null ? null : this.b.a(r0$d0.c());
                if(bitmap1 != null && bitmap2 != null && (this.c.b() == null || bitmap3 != null)) {
                    com.kakao.adfit.d.n n0 = new com.kakao.adfit.d.n(this.c, bitmap1, bitmap2, bitmap3);
                    Object object0 = s0.first(this.f.a());
                    b f$b0 = new b(this.f.c(), ((r0)object0), n0, this.f.d(), this.f.e(), this.f.b());
                    f.a(this.d, this.e, f$b0);
                    return;
                }
                Ref.IntRef ref$IntRef0 = this.a;
                int v1 = ref$IntRef0.element - 1;
                ref$IntRef0.element = v1;
                if(v1 >= 0) {
                    ref$IntRef0.element = 0;
                    f.b(this.d, this.e, this.f);
                }
            }

            @Override  // com.kakao.adfit.d.v0$c
            public void a(String s, k k0) {
                com.kakao.adfit.d.v0.c.a.a(this, s, k0);
            }

            @Override  // com.kakao.adfit.d.v0$c
            public void a(String s, Exception exception0) {
                A.checkNotNullParameter(s, "url");
                A.checkNotNullParameter(exception0, "e");
                Ref.IntRef ref$IntRef0 = this.a;
                int v = ref$IntRef0.element - 1;
                ref$IntRef0.element = v;
                if(v < 0) {
                    return;
                }
                ref$IntRef0.element = 0;
                f.b(this.d, this.e, this.f);
            }
        }

        Ref.IntRef ref$IntRef0 = new Ref.IntRef();
        ref$IntRef0.element = 2;
        ArrayList arrayList0 = new ArrayList(3);
        arrayList0.add(r0$b0.a().c());
        arrayList0.add(r0$b0.c().c());
        if(r0$b0.b() != null) {
            ++ref$IntRef0.element;
            arrayList0.add(r0$b0.b().c());
        }
        v0 v00 = new v0(this.b.a(), arrayList0);
        com.kakao.adfit.d.f.f f$f0 = new com.kakao.adfit.d.f.f(ref$IntRef0, v00, r0$b0, this, f$a0, j0);
        for(Object object0: arrayList0) {
            v00.a(((String)object0), f$f0);
        }
    }

    private final void a(a f$a0, j j0, com.kakao.adfit.d.r0.d r0$d0) {
        public static final class g implements c {
            final com.kakao.adfit.d.r0.d a;
            final j b;
            final f c;
            final a d;

            public g(com.kakao.adfit.d.r0.d r0$d0, j j0, f f0, a f$a0) {
                this.a = r0$d0;
                this.b = j0;
                this.c = f0;
                this.d = f$a0;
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
                e e0 = new e(this.a, bitmap0);
                Object object0 = s0.first(this.b.a());
                b f$b0 = new b(this.b.c(), ((r0)object0), e0, this.b.d(), this.b.e(), this.b.b());
                f.a(this.c, this.d, f$b0);
            }

            @Override  // com.kakao.adfit.d.v0$c
            public void a(String s, k k0) {
                com.kakao.adfit.d.v0.c.a.a(this, s, k0);
            }

            @Override  // com.kakao.adfit.d.v0$c
            public void a(String s, Exception exception0) {
                A.checkNotNullParameter(s, "url");
                A.checkNotNullParameter(exception0, "e");
                f.b(this.c, this.d, this.b);
            }
        }

        new v0(this.b.a(), r0$d0.c()).a(r0$d0.c(), new g(r0$d0, j0, this, f$a0));
    }

    private final void a(a f$a0, j j0, com.kakao.adfit.d.r0.h r0$h0) {
        public static final class com.kakao.adfit.d.f.h implements c {
            final Ref.IntRef a;
            final v0 b;
            final com.kakao.adfit.d.r0.h c;
            final f d;
            final a e;
            final j f;

            public com.kakao.adfit.d.f.h(Ref.IntRef ref$IntRef0, v0 v00, com.kakao.adfit.d.r0.h r0$h0, f f0, a f$a0, j j0) {
                this.a = ref$IntRef0;
                this.b = v00;
                this.c = r0$h0;
                this.d = f0;
                this.e = f$a0;
                this.f = j0;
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
                int v = this.a.element - 1;
                this.a.element = v;
                if(v != 0) {
                    return;
                }
                com.kakao.adfit.d.r0.d r0$d0 = this.c.f().a();
                A.checkNotNull(r0$d0);
                Bitmap bitmap1 = this.b.a(r0$d0.c());
                Bitmap bitmap2 = this.b.a(this.c.a().c());
                Bitmap bitmap3 = this.b.a(this.c.e().c());
                v0 v00 = this.b;
                ArrayList arrayList0 = new ArrayList();
                for(Object object0: this.c.d()) {
                    Bitmap bitmap4 = v00.a(((com.kakao.adfit.d.r0.d)object0).c());
                    if(bitmap4 != null) {
                        arrayList0.add(bitmap4);
                    }
                }
                if(bitmap1 != null && bitmap2 != null && bitmap3 != null && arrayList0.size() == this.c.d().size()) {
                    n0 n00 = new n0(this.c, bitmap1, bitmap2, bitmap3, arrayList0);
                    Object object1 = s0.first(this.f.a());
                    b f$b0 = new b(this.f.c(), ((r0)object1), n00, this.f.d(), this.f.e(), this.f.b());
                    f.a(this.d, this.e, f$b0);
                    return;
                }
                Ref.IntRef ref$IntRef0 = this.a;
                int v1 = ref$IntRef0.element - 1;
                ref$IntRef0.element = v1;
                if(v1 >= 0) {
                    ref$IntRef0.element = 0;
                    f.b(this.d, this.e, this.f);
                }
            }

            @Override  // com.kakao.adfit.d.v0$c
            public void a(String s, k k0) {
                com.kakao.adfit.d.v0.c.a.a(this, s, k0);
            }

            @Override  // com.kakao.adfit.d.v0$c
            public void a(String s, Exception exception0) {
                A.checkNotNullParameter(s, "url");
                A.checkNotNullParameter(exception0, "e");
                Ref.IntRef ref$IntRef0 = this.a;
                int v = ref$IntRef0.element - 1;
                ref$IntRef0.element = v;
                if(v < 0) {
                    return;
                }
                ref$IntRef0.element = 0;
                f.b(this.d, this.e, this.f);
            }
        }

        Ref.IntRef ref$IntRef0 = new Ref.IntRef();
        ref$IntRef0.element = r0$h0.d().size() + 3;
        ArrayList arrayList0 = new ArrayList(ref$IntRef0.element);
        com.kakao.adfit.d.r0.d r0$d0 = r0$h0.f().a();
        A.checkNotNull(r0$d0);
        arrayList0.add(r0$d0.c());
        arrayList0.add(r0$h0.a().c());
        arrayList0.add(r0$h0.e().c());
        for(Object object0: r0$h0.d()) {
            arrayList0.add(((com.kakao.adfit.d.r0.d)object0).c());
        }
        v0 v00 = new v0(this.b.a(), arrayList0);
        com.kakao.adfit.d.f.h f$h0 = new com.kakao.adfit.d.f.h(ref$IntRef0, v00, r0$h0, this, f$a0, j0);
        for(Object object1: arrayList0) {
            v00.a(((String)object1), f$h0);
        }
    }

    private final void a(a f$a0, AdError adError0, String s, n n0) {
        this.a(f$a0, adError0.getErrorCode(), s, n0);
    }

    private final void a(a f$a0, b f$b0) {
        String s = f$b0.b();
        if(f$b0.d().C()) {
            this.a(f$a0, f$b0, "House ad is loaded. [id = " + s + ']');
            return;
        }
        this.a(f$a0, f$b0, "Native ad is loaded. [id = " + s + ']');
    }

    private final void a(a f$a0, b f$b0, String s) {
        if(!this.f) {
            com.kakao.adfit.n.f.e((this.a + " loading is already finished, or not started"));
            return;
        }
        this.b();
        f$a0.a(f$b0, s);
    }

    public static final void a(f f0, a f$a0, b f$b0) {
        f0.a(f$a0, f$b0);
    }

    public final void a(a f$a0) {
        static final class com.kakao.adfit.d.f.c extends Lambda implements l {
            final f a;

            public com.kakao.adfit.d.f.c(f f0) {
                this.a = f0;
                super(1);
            }

            public final void a(h h0) {
                A.checkNotNullParameter(h0, "it");
                com.kakao.adfit.n.f.d((this.a.a + " request native ad. [url = " + h0.q() + ']'));
                this.a.a(h0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.a(((h)object0));
                return L.INSTANCE;
            }
        }


        static final class com.kakao.adfit.d.f.d extends Lambda implements l {
            final f a;
            final a b;

            public com.kakao.adfit.d.f.d(f f0, a f$a0) {
                this.a = f0;
                this.b = f$a0;
                super(1);
            }

            public final void a(j j0) {
                A.checkNotNullParameter(j0, "response");
                this.a.a(this.b, j0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.a(((j)object0));
                return L.INSTANCE;
            }
        }


        static final class com.kakao.adfit.d.f.e extends Lambda implements q {
            final f a;
            final a b;

            public com.kakao.adfit.d.f.e(f f0, a f$a0) {
                this.a = f0;
                this.b = f$a0;
                super(3);
            }

            public final void a(int v, String s, n n0) {
                A.checkNotNullParameter(s, "message");
                this.a.a(this.b, v, "Request failed. [error = " + v + ", " + s + ']', n0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                this.a(((Number)object0).intValue(), ((String)object1), ((n)object2));
                return L.INSTANCE;
            }
        }

        A.checkNotNullParameter(f$a0, "callback");
        if(this.f) {
            com.kakao.adfit.n.f.e((this.a + " loading is already started."));
            return;
        }
        this.b(f$a0);
        com.kakao.adfit.d.f.c f$c0 = new com.kakao.adfit.d.f.c(this);
        com.kakao.adfit.d.f.d f$d0 = new com.kakao.adfit.d.f.d(this, f$a0);
        com.kakao.adfit.d.f.e f$e0 = new com.kakao.adfit.d.f.e(this, f$a0);
        this.d.a(this.b, 1, f$c0, f$d0, f$e0);
    }

    public final boolean a() {
        return this.f;
    }

    private final void b() {
        this.f = false;
        this.a(null);
    }

    private final void b(a f$a0) {
        this.f = true;
        f$a0.a();
    }

    private final void b(a f$a0, j j0) {
        this.a(f$a0, AdError.HTTP_FAILED, "Loading failed. [id = " + j0.c() + ']', j0.d());
    }

    public static final void b(f f0, a f$a0, j j0) {
        f0.b(f$a0, j0);
    }
}

