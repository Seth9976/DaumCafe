package com.kakao.adfit.d;

import android.content.Context;
import androidx.lifecycle.F;
import androidx.lifecycle.J;
import androidx.lifecycle.Lifecycle.Event;
import androidx.lifecycle.Lifecycle.State;
import androidx.lifecycle.y;
import com.kakao.adfit.n.k;
import com.kakao.adfit.n.v;
import kotlin.jvm.internal.A;

public final class b implements F {
    public abstract class a {
        public static final int[] a;

        static {
            int[] arr_v = new int[Lifecycle.Event.values().length];
            try {
                arr_v[Lifecycle.Event.ON_START.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[Lifecycle.Event.ON_RESUME.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[Lifecycle.Event.ON_PAUSE.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            a.a = arr_v;
        }
    }

    private final y a;
    private final J b;
    private boolean c;
    private boolean d;

    public b(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this((context0 instanceof F ? ((F)context0) : null));
    }

    public b(F f0) {
        this((f0 == null ? null : f0.getLifecycle()));
    }

    public b(y y0) {
        public static final class com.kakao.adfit.d.b.b implements v {
            final b a;

            public com.kakao.adfit.d.b.b(b b0) {
                this.a = b0;
                super();
            }

            @Override  // com.kakao.adfit.n.v
            public void a() {
            }

            public void a(Lifecycle.Event lifecycle$Event0) {
                A.checkNotNullParameter(lifecycle$Event0, "next");
                if(!b.b(this.a)) {
                    if(b.c(this.a)) {
                        switch(a.a[lifecycle$Event0.ordinal()]) {
                            case 1: 
                            case 2: 
                            case 3: {
                                b.a(this.a).handleLifecycleEvent(Lifecycle.Event.ON_STOP);
                                return;
                            }
                        }
                    }
                    b.a(this.a).handleLifecycleEvent(lifecycle$Event0);
                }
            }

            @Override  // com.kakao.adfit.n.v
            public void a(k k0) {
                com.kakao.adfit.n.v.a.a(this, k0);
            }

            @Override  // com.kakao.adfit.n.v
            public void a(Object object0) {
                this.a(((Lifecycle.Event)object0));
            }
        }

        super();
        this.a = y0;
        this.b = new J(this);
        this.c = true;
        if(y0 != null) {
            com.kakao.adfit.common.lifecycle.a.a(y0, new com.kakao.adfit.d.b.b(this));
        }
    }

    public static final J a(b b0) {
        return b0.b;
    }

    public final void a() {
        if(this.b.getCurrentState() != Lifecycle.State.DESTROYED) {
            this.c = true;
            this.d = true;
            this.b.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        }
    }

    public static final boolean b(b b0) {
        return b0.d;
    }

    public final void b() {
        Lifecycle.State lifecycle$State0;
        if(this.c && !this.d) {
            this.c = false;
            y y0 = this.a;
            if(y0 == null) {
                lifecycle$State0 = Lifecycle.State.RESUMED;
            }
            else {
                lifecycle$State0 = y0.getCurrentState();
                if(lifecycle$State0 == null) {
                    lifecycle$State0 = Lifecycle.State.RESUMED;
                }
            }
            A.checkNotNullExpressionValue(lifecycle$State0, "contextLifecycle?.curren…: Lifecycle.State.RESUMED");
            if(lifecycle$State0.isAtLeast(Lifecycle.State.RESUMED)) {
                this.b.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
                return;
            }
            if(lifecycle$State0.isAtLeast(Lifecycle.State.STARTED)) {
                this.b.handleLifecycleEvent(Lifecycle.Event.ON_START);
            }
        }
    }

    public static final boolean c(b b0) {
        return b0.c;
    }

    public final void c() {
        if(!this.c && !this.d) {
            this.c = true;
            if(this.b.getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                this.b.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
            }
        }
    }

    @Override  // androidx.lifecycle.F
    public y getLifecycle() {
        return this.b;
    }
}

