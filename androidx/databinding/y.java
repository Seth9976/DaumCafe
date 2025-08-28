package androidx.databinding;

import androidx.lifecycle.F;
import androidx.lifecycle.G;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.L0;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.l;

public final class Y implements B {
    public WeakReference b;
    public N0 c;
    public final Z d;

    public Y(W w0, int v, ReferenceQueue referenceQueue0) {
        A.checkNotNullParameter(referenceQueue0, "referenceQueue");
        super();
        this.d = new Z(w0, v, this, referenceQueue0);
    }

    public static final Z access$getListener$p(Y y0) {
        return y0.d;
    }

    @Override  // androidx.databinding.B
    public void addListener(Object object0) {
        this.addListener(((h)object0));
    }

    public void addListener(h h0) {
        WeakReference weakReference0 = this.b;
        if(weakReference0 != null) {
            F f0 = (F)weakReference0.get();
            if(f0 != null && h0 != null) {
                N0 n00 = this.c;
                if(n00 != null) {
                    L0.cancel$default(n00, null, 1, null);
                }
                this.c = l.launch$default(G.getLifecycleScope(f0), null, null, new ViewDataBindingKtx.StateFlowListener.startCollection.1(f0, h0, this, null), 3, null);
            }
        }
    }

    @Override  // androidx.databinding.B
    public Z getListener() {
        return this.d;
    }

    @Override  // androidx.databinding.B
    public void removeListener(Object object0) {
        this.removeListener(((h)object0));
    }

    public void removeListener(h h0) {
        N0 n00 = this.c;
        if(n00 != null) {
            L0.cancel$default(n00, null, 1, null);
        }
        this.c = null;
    }

    @Override  // androidx.databinding.B
    public void setLifecycleOwner(F f0) {
        if((this.b == null ? null : ((F)this.b.get())) == f0) {
            return;
        }
        N0 n00 = this.c;
        if(n00 != null) {
            L0.cancel$default(n00, null, 1, null);
        }
        if(f0 == null) {
            this.b = null;
            return;
        }
        this.b = new WeakReference(f0);
        h h0 = (h)this.d.getTarget();
        if(h0 != null) {
            N0 n01 = this.c;
            if(n01 != null) {
                L0.cancel$default(n01, null, 1, null);
            }
            this.c = l.launch$default(G.getLifecycleScope(f0), null, null, new ViewDataBindingKtx.StateFlowListener.startCollection.1(f0, h0, this, null), 3, null);
        }
    }
}

