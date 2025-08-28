package kotlinx.coroutines.selects;

import U7.q;
import kotlin.jvm.internal.s;

public final class f implements e {
    public final Object a;
    public final q b;
    public final q c;
    public final q d;

    public f(Object object0, q q0, q q1) {
        super();
        this.a = object0;
        this.b = q0;
        this.c = q1;
        this.d = p.access$getDUMMY_PROCESS_RESULT_FUNCTION$p();
    }

    public f(Object object0, q q0, q q1, int v, s s0) {
        if((v & 4) != 0) {
            q1 = null;
        }
        this(object0, q0, q1);
    }

    @Override  // kotlinx.coroutines.selects.e
    public Object getClauseObject() {
        return this.a;
    }

    @Override  // kotlinx.coroutines.selects.e
    public q getOnCancellationConstructor() {
        return this.c;
    }

    @Override  // kotlinx.coroutines.selects.e
    public q getProcessResFunc() {
        return this.d;
    }

    @Override  // kotlinx.coroutines.selects.e
    public q getRegFunc() {
        return this.b;
    }
}

