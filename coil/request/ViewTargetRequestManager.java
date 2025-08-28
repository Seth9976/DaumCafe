package coil.request;

import U7.p;
import android.view.View.OnAttachStateChangeListener;
import android.view.View;
import coil.util.q;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.r;
import kotlinx.coroutines.D0;
import kotlinx.coroutines.L0;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.b0;
import kotlinx.coroutines.c1;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.l;

public final class ViewTargetRequestManager implements View.OnAttachStateChangeListener {
    public final View b;
    public z c;
    public N0 d;
    public A e;
    public boolean f;

    public ViewTargetRequestManager(View view0) {
        super();
        this.b = view0;
    }

    public final void dispose() {
        __monitor_enter(this);
        try {
            N0 n00 = this.d;
            if(n00 != null) {
                L0.cancel$default(n00, null, 1, null);
            }
            c1 c10 = j0.getMain().getImmediate();
            coil.request.ViewTargetRequestManager.dispose.1 viewTargetRequestManager$dispose$10 = new p(null) {
                int label;

                {
                    ViewTargetRequestManager.this = viewTargetRequestManager0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new coil.request.ViewTargetRequestManager.dispose.1(ViewTargetRequestManager.this, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((coil.request.ViewTargetRequestManager.dispose.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    if(this.label != 0) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                    r.throwOnFailure(object0);
                    ViewTargetRequestManager.this.setRequest(null);
                    return L.INSTANCE;
                }
            };
            this.d = l.launch$default(D0.INSTANCE, c10, null, viewTargetRequestManager$dispose$10, 2, null);
            this.c = null;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public final z getDisposable(b0 b00) {
        z z1;
        z z0;
        __monitor_enter(this);
        try {
            z0 = this.c;
            if(z0 == null || !q.isMainThread() || !this.f) {
                N0 n00 = this.d;
                if(n00 != null) {
                    L0.cancel$default(n00, null, 1, null);
                }
                this.d = null;
                z1 = new z(this.b, b00);
                this.c = z1;
                goto label_9;
            }
            goto label_11;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_9:
        __monitor_exit(this);
        return z1;
        try {
        label_11:
            this.f = false;
            z0.setJob(b00);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return z0;
    }

    public final m getResult() {
        m m0;
        __monitor_enter(this);
        try {
            z z0 = this.c;
            if(z0 == null) {
                m0 = null;
            }
            else {
                b0 b00 = z0.getJob();
                m0 = b00 == null ? null : ((m)q.getCompletedOrNull(b00));
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return m0;
    }

    public final boolean isDisposed(z z0) {
        __monitor_enter(this);
        __monitor_exit(this);
        return z0 != this.c;
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view0) {
        A a0 = this.e;
        if(a0 == null) {
            return;
        }
        this.f = true;
        a0.restart();
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view0) {
        A a0 = this.e;
        if(a0 != null) {
            a0.dispose();
        }
    }

    public final void setRequest(A a0) {
        A a1 = this.e;
        if(a1 != null) {
            a1.dispose();
        }
        this.e = a0;
    }
}

