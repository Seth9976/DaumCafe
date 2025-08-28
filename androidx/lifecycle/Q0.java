package androidx.lifecycle;

import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.P;
import kotlinx.coroutines.flow.StateFlowImpl;

public final class q0 extends X {
    public final String a;
    public r0 b;

    public q0(r0 r00, String s) {
        A.checkNotNullParameter(s, "key");
        super();
        this.a = s;
        this.b = r00;
    }

    public q0(r0 r00, String s, Object object0) {
        A.checkNotNullParameter(s, "key");
        super(object0);
        this.a = s;
        this.b = r00;
    }

    public final void detach() {
        this.b = null;
    }

    @Override  // androidx.lifecycle.X
    public void setValue(Object object0) {
        r0 r00 = this.b;
        if(r00 != null) {
            r0.access$getRegular$p(r00).put(this.a, object0);
            P p0 = (P)r0.access$getFlows$p(r00).get(this.a);
            if(p0 != null) {
                ((StateFlowImpl)p0).setValue(object0);
            }
        }
        super.setValue(object0);
    }
}

