package androidx.activity;

import U7.l;
import android.os.Build.VERSION;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.core.util.a;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.State;
import androidx.lifecycle.y;
import java.util.ListIterator;
import kotlin.L;
import kotlin.collections.v;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class OnBackPressedDispatcher {
    public final Runnable a;
    public final a b;
    public final v c;
    public G d;
    public final OnBackInvokedCallback e;
    public OnBackInvokedDispatcher f;
    public boolean g;
    public boolean h;

    public OnBackPressedDispatcher() {
        this(null, 1, null);
    }

    public OnBackPressedDispatcher(Runnable runnable0) {
        this(runnable0, null);
    }

    public OnBackPressedDispatcher(Runnable runnable0, int v, s s0) {
        if((v & 1) != 0) {
            runnable0 = null;
        }
        this(runnable0);
    }

    public OnBackPressedDispatcher(Runnable runnable0, a a0) {
        super();
        OnBackInvokedCallback onBackInvokedCallback0;
        this.a = runnable0;
        this.b = a0;
        this.c = new v();
        int v = Build.VERSION.SDK_INT;
        if(v >= 33) {
            if(v >= 34) {
                androidx.activity.OnBackPressedDispatcher.1 onBackPressedDispatcher$10 = new l() {
                    {
                        OnBackPressedDispatcher.this = onBackPressedDispatcher0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((d)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(d d0) {
                        A.checkNotNullParameter(d0, "backEvent");
                        OnBackPressedDispatcher.this.c(d0);
                    }
                };
                androidx.activity.OnBackPressedDispatcher.2 onBackPressedDispatcher$20 = new l() {
                    {
                        OnBackPressedDispatcher.this = onBackPressedDispatcher0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((d)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(d d0) {
                        A.checkNotNullParameter(d0, "backEvent");
                        OnBackPressedDispatcher.this.b(d0);
                    }
                };
                androidx.activity.OnBackPressedDispatcher.3 onBackPressedDispatcher$30 = new U7.a() {
                    {
                        OnBackPressedDispatcher.this = onBackPressedDispatcher0;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        OnBackPressedDispatcher.this.onBackPressed();
                    }
                };
                androidx.activity.OnBackPressedDispatcher.4 onBackPressedDispatcher$40 = new U7.a() {
                    {
                        OnBackPressedDispatcher.this = onBackPressedDispatcher0;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        OnBackPressedDispatcher.this.a();
                    }
                };
                onBackInvokedCallback0 = K.INSTANCE.createOnBackAnimationCallback(onBackPressedDispatcher$10, onBackPressedDispatcher$20, onBackPressedDispatcher$30, onBackPressedDispatcher$40);
            }
            else {
                androidx.activity.OnBackPressedDispatcher.5 onBackPressedDispatcher$50 = new U7.a() {
                    {
                        OnBackPressedDispatcher.this = onBackPressedDispatcher0;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        OnBackPressedDispatcher.this.onBackPressed();
                    }
                };
                onBackInvokedCallback0 = I.INSTANCE.createOnBackInvokedCallback(onBackPressedDispatcher$50);
            }
            this.e = onBackInvokedCallback0;
        }
    }

    public final void a() {
        G g0 = this.d;
        if(g0 == null) {
            Object object0 = null;
            ListIterator listIterator0 = this.c.listIterator(this.c.size());
            while(listIterator0.hasPrevious()) {
                Object object1 = listIterator0.previous();
                if(((G)object1).isEnabled()) {
                    object0 = object1;
                    break;
                }
            }
            g0 = (G)object0;
        }
        this.d = null;
        if(g0 != null) {
            g0.handleOnBackCancelled();
        }
    }

    public final void addCallback(G g0) {
        A.checkNotNullParameter(g0, "onBackPressedCallback");
        this.addCancellableCallback$activity_release(g0);
    }

    public final void addCallback(F f0, G g0) {
        A.checkNotNullParameter(f0, "owner");
        A.checkNotNullParameter(g0, "onBackPressedCallback");
        y y0 = f0.getLifecycle();
        if(y0.getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        g0.addCancellable(new androidx.activity.L(this, y0, g0));
        this.e();
        g0.setEnabledChangedCallback$activity_release(new U7.a() {
            {
                super(0, object0, OnBackPressedDispatcher.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                ((OnBackPressedDispatcher)this.receiver).e();
            }
        });
    }

    public final e addCancellableCallback$activity_release(G g0) {
        A.checkNotNullParameter(g0, "onBackPressedCallback");
        this.c.add(g0);
        e e0 = new M(this, g0);
        g0.addCancellable(e0);
        this.e();
        g0.setEnabledChangedCallback$activity_release(new U7.a() {
            {
                super(0, object0, OnBackPressedDispatcher.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                ((OnBackPressedDispatcher)this.receiver).e();
            }
        });
        return e0;
    }

    public final void b(d d0) {
        G g0 = this.d;
        if(g0 == null) {
            Object object0 = null;
            ListIterator listIterator0 = this.c.listIterator(this.c.size());
            while(listIterator0.hasPrevious()) {
                Object object1 = listIterator0.previous();
                if(((G)object1).isEnabled()) {
                    object0 = object1;
                    break;
                }
            }
            g0 = (G)object0;
        }
        if(g0 != null) {
            g0.handleOnBackProgressed(d0);
        }
    }

    public final void c(d d0) {
        Object object0 = null;
        ListIterator listIterator0 = this.c.listIterator(this.c.size());
        while(listIterator0.hasPrevious()) {
            Object object1 = listIterator0.previous();
            if(((G)object1).isEnabled()) {
                object0 = object1;
                break;
            }
        }
        if(this.d != null) {
            this.a();
        }
        this.d = (G)object0;
        if(((G)object0) != null) {
            ((G)object0).handleOnBackStarted(d0);
        }
    }

    public final void d(boolean z) {
        OnBackInvokedDispatcher onBackInvokedDispatcher0 = this.f;
        OnBackInvokedCallback onBackInvokedCallback0 = this.e;
        if(onBackInvokedDispatcher0 != null && onBackInvokedCallback0 != null) {
            if(z && !this.g) {
                I.INSTANCE.registerOnBackInvokedCallback(onBackInvokedDispatcher0, 0, onBackInvokedCallback0);
                this.g = true;
                return;
            }
            if(!z && this.g) {
                I.INSTANCE.unregisterOnBackInvokedCallback(onBackInvokedDispatcher0, onBackInvokedCallback0);
                this.g = false;
            }
        }
    }

    public final void dispatchOnBackCancelled() {
        this.a();
    }

    public final void dispatchOnBackProgressed(d d0) {
        A.checkNotNullParameter(d0, "backEvent");
        this.b(d0);
    }

    public final void dispatchOnBackStarted(d d0) {
        A.checkNotNullParameter(d0, "backEvent");
        this.c(d0);
    }

    public final void e() {
        boolean z = this.h;
        boolean z1 = false;
        v v0 = this.c;
        if(v0 == null || !v0.isEmpty()) {
            for(Object object0: v0) {
                if(((G)object0).isEnabled()) {
                    z1 = true;
                    break;
                }
                if(false) {
                    break;
                }
            }
        }
        this.h = z1;
        if(z1 != z) {
            a a0 = this.b;
            if(a0 != null) {
                a0.accept(Boolean.valueOf(z1));
            }
            if(Build.VERSION.SDK_INT >= 33) {
                this.d(z1);
            }
        }
    }

    public final boolean hasEnabledCallbacks() {
        return this.h;
    }

    public final void onBackPressed() {
        G g0 = this.d;
        if(g0 == null) {
            Object object0 = null;
            ListIterator listIterator0 = this.c.listIterator(this.c.size());
            while(listIterator0.hasPrevious()) {
                Object object1 = listIterator0.previous();
                if(((G)object1).isEnabled()) {
                    object0 = object1;
                    break;
                }
            }
            g0 = (G)object0;
        }
        this.d = null;
        if(g0 != null) {
            g0.handleOnBackPressed();
            return;
        }
        Runnable runnable0 = this.a;
        if(runnable0 != null) {
            runnable0.run();
        }
    }

    public final void setOnBackInvokedDispatcher(OnBackInvokedDispatcher onBackInvokedDispatcher0) {
        A.checkNotNullParameter(onBackInvokedDispatcher0, "invoker");
        this.f = onBackInvokedDispatcher0;
        this.d(this.h);
    }
}

