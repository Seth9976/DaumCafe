package com.kakao.adfit.a;

import U7.a;
import android.content.Context;
import com.kakao.adfit.n.k;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.L;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.jvm.internal.s;

public final class c {
    public static class d {
        private CopyOnWriteArrayList a;

        public d() {
            super();
            this.a = new CopyOnWriteArrayList();
        }

        private final boolean a(a a0) {
            CopyOnWriteArrayList copyOnWriteArrayList0 = this.a;
            if(copyOnWriteArrayList0 == null) {
                return false;
            }
            copyOnWriteArrayList0.add(a0);
            return true;
        }

        public final void a() {
            this.a = null;
        }

        public final k b(a a0) {
            public static final class com.kakao.adfit.a.c.d.a implements k {
                private boolean b;
                final Ref.ObjectRef c;
                final a d;

                public com.kakao.adfit.a.c.d.a(Ref.ObjectRef ref$ObjectRef0, a a0) {
                    this.c = ref$ObjectRef0;
                    this.d = a0;
                    super();
                }

                @Override  // com.kakao.adfit.n.k
                public void a() {
                    if(this.b()) {
                        return;
                    }
                    this.b = true;
                    d c$d0 = (d)this.c.element;
                    if(c$d0 != null) {
                        c$d0.c(this.d);
                    }
                    this.c.element = null;
                }

                public boolean b() {
                    return this.b;
                }
            }

            A.checkNotNullParameter(a0, "observer");
            if(this.a(a0)) {
                Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
                ref$ObjectRef0.element = this;
                return new com.kakao.adfit.a.c.d.a(ref$ObjectRef0, a0);
            }
            return k.a.a();
        }

        public final boolean b() {
            return this.a == null;
        }

        private final boolean c(a a0) {
            CopyOnWriteArrayList copyOnWriteArrayList0 = this.a;
            if(copyOnWriteArrayList0 == null) {
                return false;
            }
            copyOnWriteArrayList0.remove(a0);
            return true;
        }

        public void c() {
            CopyOnWriteArrayList copyOnWriteArrayList0 = this.a;
            if(copyOnWriteArrayList0 == null) {
                return;
            }
            for(Object object0: copyOnWriteArrayList0) {
                ((a)object0).invoke();
            }
        }
    }

    public static final class e extends d {
        public e() {
            super();
        }

        @Override  // com.kakao.adfit.a.c$d
        public void c() {
            super.c();
            this.a();
        }
    }

    private final List a;
    private final e b;
    private final e c;
    private final e d;
    private final e e;
    private final d f;

    public c(Context context0, com.kakao.adfit.a.a a0, com.kakao.adfit.a.d d0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(a0, "ad");
        this(context0, a0.a(), d0);
    }

    public c(Context context0, com.kakao.adfit.a.a a0, com.kakao.adfit.a.d d0, int v, s s0) {
        if((v & 4) != 0) {
            d0 = null;
        }
        this(context0, a0, d0);
    }

    public c(Context context0, com.kakao.adfit.a.e e0, com.kakao.adfit.a.d d0) {
        static final class com.kakao.adfit.a.c.a extends Lambda implements a {
            final Context a;
            final ArrayList b;

            public com.kakao.adfit.a.c.a(Context context0, ArrayList arrayList0) {
                this.a = context0;
                this.b = arrayList0;
                super(0);
            }

            public final void a() {
                g.a(this.a).a(this.b);
            }

            @Override  // U7.a
            public Object invoke() {
                this.a();
                return L.INSTANCE;
            }
        }


        static final class b extends Lambda implements a {
            final Context a;
            final ArrayList b;

            public b(Context context0, ArrayList arrayList0) {
                this.a = context0;
                this.b = arrayList0;
                super(0);
            }

            public final void a() {
                g.a(this.a).a(this.b);
            }

            @Override  // U7.a
            public Object invoke() {
                this.a();
                return L.INSTANCE;
            }
        }


        static final class com.kakao.adfit.a.c.c extends Lambda implements a {
            final Context a;
            final ArrayList b;

            public com.kakao.adfit.a.c.c(Context context0, ArrayList arrayList0) {
                this.a = context0;
                this.b = arrayList0;
                super(0);
            }

            public final void a() {
                g.a(this.a).a(this.b);
            }

            @Override  // U7.a
            public Object invoke() {
                this.a();
                return L.INSTANCE;
            }
        }

        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(e0, "tracker");
        this(e0.a());
        if(d0 != null) {
            if(d0.e()) {
                this.b.a();
            }
            if(d0.c()) {
                this.c.a();
            }
            if(d0.f()) {
                this.d.a();
            }
        }
        Context context1 = context0.getApplicationContext();
        ArrayList arrayList0 = e0.d();
        ArrayList arrayList1 = null;
        if(arrayList0.isEmpty()) {
            arrayList0 = null;
        }
        if(arrayList0 != null) {
            com.kakao.adfit.a.c.a c$a0 = new com.kakao.adfit.a.c.a(context1, arrayList0);
            this.b.b(c$a0);
        }
        ArrayList arrayList2 = e0.e().isEmpty() ? null : e0.e();
        if(arrayList2 != null) {
            b c$b0 = new b(context1, arrayList2);
            this.d.b(c$b0);
        }
        ArrayList arrayList3 = e0.c();
        if(!arrayList3.isEmpty()) {
            arrayList1 = arrayList3;
        }
        if(arrayList1 != null) {
            com.kakao.adfit.a.c.c c$c0 = new com.kakao.adfit.a.c.c(context1, arrayList1);
            this.e.b(c$c0);
        }
    }

    public c(List list0) {
        A.checkNotNullParameter(list0, "clickTrackers");
        super();
        this.a = list0;
        this.b = new e();
        this.c = new e();
        this.d = new e();
        this.e = new e();
        this.f = new d();
    }

    public c(List list0, int v, s s0) {
        if((v & 1) != 0) {
            list0 = h0.emptyList();
        }
        this(list0);
    }

    public final d a() {
        return this.f;
    }

    public final List b() {
        return this.a;
    }

    public final e c() {
        return this.c;
    }

    public final e d() {
        return this.e;
    }

    public final e e() {
        return this.b;
    }

    public final e f() {
        return this.d;
    }
}

