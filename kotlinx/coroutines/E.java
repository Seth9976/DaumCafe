package kotlinx.coroutines;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.A;

public final class e extends S0 {
    private volatile Object _disposer$volatile;
    public final r e;
    public final g f;
    public static final AtomicReferenceFieldUpdater g;
    public l0 handle;

    static {
        e.g = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "_disposer$volatile");
    }

    public e(g g0, r r0) {
        this.f = g0;
        super();
        this.e = r0;
    }

    public final f getDisposer() {
        return (f)e.g.get(this);
    }

    public final l0 getHandle() {
        l0 l00 = this.handle;
        if(l00 != null) {
            return l00;
        }
        A.throwUninitializedPropertyAccessException("handle");
        return null;
    }

    @Override  // kotlinx.coroutines.S0
    public void invoke(Throwable throwable0) {
        r r0 = this.e;
        if(throwable0 == null) {
            g g0 = this.f;
            if(g.access$getNotCompletedCount$volatile$FU().decrementAndGet(g0) == 0) {
                b0[] arr_b0 = g.access$getDeferreds$p(g0);
                ArrayList arrayList0 = new ArrayList(arr_b0.length);
                for(int v = 0; v < arr_b0.length; ++v) {
                    arrayList0.add(arr_b0[v].getCompleted());
                }
                r0.resumeWith(arrayList0);
            }
        }
        else {
            Object object0 = r0.tryResumeWithException(throwable0);
            if(object0 != null) {
                r0.completeResume(object0);
                f f0 = this.getDisposer();
                if(f0 != null) {
                    f0.disposeAll();
                }
            }
        }
    }

    public final void setDisposer(f f0) {
        e.g.set(this, f0);
    }

    public final void setHandle(l0 l00) {
        this.handle = l00;
    }
}

