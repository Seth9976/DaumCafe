package kotlinx.coroutines.selects;

import U7.q;
import kotlin.jvm.internal.s;

public final class h implements g {
    public final Object a;
    public final q b;
    public final q c;
    public final q d;

    public h(Object object0, q q0, q q1, q q2) {
        super();
        this.a = object0;
        this.b = q0;
        this.c = q1;
        this.d = q2;
    }

    public h(Object object0, q q0, q q1, q q2, int v, s s0) {
        if((v & 8) != 0) {
            q2 = null;
        }
        this(object0, q0, q1, q2);
    }

    @Override  // kotlinx.coroutines.selects.g
    public Object getClauseObject() {
        return this.a;
    }

    @Override  // kotlinx.coroutines.selects.g
    public q getOnCancellationConstructor() {
        return this.d;
    }

    @Override  // kotlinx.coroutines.selects.g
    public q getProcessResFunc() {
        return this.c;
    }

    @Override  // kotlinx.coroutines.selects.g
    public q getRegFunc() {
        return this.b;
    }
}

