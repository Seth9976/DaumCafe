package com.kakao.adfit.d;

import android.content.Context;
import com.kakao.adfit.a.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;

public final class p0 extends o {
    public static final class b {
        private final d a;
        private final String b;
        private final String c;
        private final String d;
        private final k e;
        private final f f;
        private final List g;

        public b(d r0$d0, String s, String s1, String s2, k r0$k0, f r0$f0, List list0) {
            A.checkNotNullParameter(r0$d0, "image");
            A.checkNotNullParameter(r0$f0, "link");
            A.checkNotNullParameter(list0, "exposeTrackers");
            super();
            this.a = r0$d0;
            this.b = s;
            this.c = s1;
            this.d = s2;
            this.e = r0$k0;
            this.f = r0$f0;
            this.g = list0;
        }

        public b(a r0$i$a0) {
            A.checkNotNullParameter(r0$i$a0, "item");
            this(r0$i$a0.c(), r0$i$a0.f(), r0$i$a0.e(), r0$i$a0.b(), r0$i$a0.a(), new f(r0$i$a0.d(), r0$i$a0.g().a()), r0$i$a0.g().b());
        }

        public final k a() {
            return this.e;
        }

        public final String b() {
            return this.d;
        }

        public final List c() {
            return this.g;
        }

        public final d d() {
            return this.a;
        }

        public final f e() {
            return this.f;
        }

        public final String f() {
            return this.c;
        }

        public final String g() {
            return this.b;
        }
    }

    private final List b;
    private final c c;
    private final v0 d;

    public p0(Context context0, i r0$i0, c c0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(r0$i0, "expandable");
        A.checkNotNullParameter(c0, "event");
        List list0 = r0$i0.b();
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        for(Object object0: list0) {
            arrayList0.add(new b(((a)object0)));
        }
        this(context0, arrayList0, c0);
    }

    public p0(Context context0, List list0, c c0) {
        public static final class com.kakao.adfit.d.p0.a implements e {
            public com.kakao.adfit.d.p0.a() {
                super();
            }

            @Override  // com.kakao.adfit.d.v0$e
            public void a() {
            }

            @Override  // com.kakao.adfit.d.v0$e
            public void a(com.kakao.adfit.n.k k0) {
                com.kakao.adfit.d.v0.e.a.a(this, k0);
            }

            @Override  // com.kakao.adfit.d.v0$e
            public void b() {
            }

            @Override  // com.kakao.adfit.d.v0$e
            public void c() {
            }
        }

        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(list0, "items");
        A.checkNotNullParameter(c0, "event");
        super();
        this.b = list0;
        this.c = c0;
        ArrayList arrayList0 = new ArrayList(list0.size());
        for(Object object0: list0) {
            arrayList0.add(((b)object0).d().c());
        }
        v0 v00 = new v0(context0, arrayList0);
        this.d = v00;
        v00.a(new com.kakao.adfit.d.p0.a());
    }

    @Override  // com.kakao.adfit.d.o
    public c a() {
        return this.c;
    }

    public final v0 c() {
        return this.d;
    }

    public final List d() {
        return this.b;
    }
}

