package com.kakao.adfit.common.lifecycle;

import androidx.lifecycle.E;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.Event;
import androidx.lifecycle.Lifecycle.State;
import androidx.lifecycle.Z;
import androidx.lifecycle.y;
import com.kakao.adfit.n.k;
import com.kakao.adfit.n.v;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001D\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\f\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u000F\u0010\u000B\u001A\u00020\nH\u0002¢\u0006\u0004\b\u000B\u0010\fJ\u001F\u0010\u0010\u001A\u00020\n2\u0006\u0010\u000E\u001A\u00020\r2\u0006\u0010\u000F\u001A\u00020\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u000F\u0010\u0012\u001A\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\fR\"\u0010\u0004\u001A\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\u00030\u00030\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000B\u0010\u0015R\u001E\u0010\u0007\u001A\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001A\u001A\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\u0016\u0010\u0019¨\u0006\u001B"}, d2 = {"Lcom/kakao/adfit/common/lifecycle/AdFitLifecycleObserver;", "Landroidx/lifecycle/E;", "Lcom/kakao/adfit/n/k;", "Landroidx/lifecycle/y;", "lifecycle", "Lcom/kakao/adfit/n/v;", "Landroidx/lifecycle/Lifecycle$Event;", "observer", "<init>", "(Landroidx/lifecycle/y;Lcom/kakao/adfit/n/v;)V", "Lkotlin/L;", "b", "()V", "Landroidx/lifecycle/F;", "source", "event", "onEvent", "(Landroidx/lifecycle/F;Landroidx/lifecycle/Lifecycle$Event;)V", "a", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "Ljava/lang/ref/WeakReference;", "c", "Lcom/kakao/adfit/n/v;", "", "()Z", "isDisposed", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1})
final class AdFitLifecycleObserver implements E, k {
    private final WeakReference b;
    private v c;

    public AdFitLifecycleObserver(y y0, v v0) {
        A.checkNotNullParameter(y0, "lifecycle");
        A.checkNotNullParameter(v0, "observer");
        super();
        this.b = new WeakReference(y0);
        this.c = v0;
        v0.a(this);
        if(!this.c()) {
            if(y0.getCurrentState() == Lifecycle.State.DESTROYED) {
                v0.a(Lifecycle.Event.ON_DESTROY);
                this.b();
                return;
            }
            y0.addObserver(this);
        }
    }

    @Override  // com.kakao.adfit.n.k
    public void a() {
        if(this.c != null) {
            this.c = null;
            y y0 = (y)this.b.get();
            if(y0 != null) {
                y0.removeObserver(this);
            }
        }
    }

    private final void b() {
        v v0 = this.c;
        if(v0 != null) {
            this.a();
            v0.a();
        }
    }

    public boolean c() {
        return this.c == null;
    }

    @Z(Lifecycle.Event.ON_ANY)
    public final void onEvent(F f0, Lifecycle.Event lifecycle$Event0) {
        A.checkNotNullParameter(f0, "source");
        A.checkNotNullParameter(lifecycle$Event0, "event");
        v v0 = this.c;
        if(v0 != null) {
            v0.a(lifecycle$Event0);
            if(lifecycle$Event0 == Lifecycle.Event.ON_DESTROY) {
                this.b();
            }
            return;
        }
        f0.getLifecycle().removeObserver(this);
    }
}

