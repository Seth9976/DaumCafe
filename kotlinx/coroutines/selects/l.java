package kotlinx.coroutines.selects;

import U7.q;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.internal.K;
import kotlinx.coroutines.l0;

public final class l {
    public final q a;
    public final q b;
    public final Object c;
    public final Object clauseObject;
    public final Object d;
    public Object disposableHandleOrSegment;
    public final m e;
    public int indexInSegment;
    public final q onCancellationConstructor;

    public l(m m0, Object object0, q q0, q q1, Object object1, Object object2, q q2) {
        this.e = m0;
        super();
        this.clauseObject = object0;
        this.a = q0;
        this.b = q1;
        this.c = object1;
        this.d = object2;
        this.onCancellationConstructor = q2;
        this.indexInSegment = -1;
    }

    public final U7.l createOnCancellationAction(n n0, Object object0) {
        return this.onCancellationConstructor == null ? null : ((U7.l)this.onCancellationConstructor.invoke(n0, this.c, object0));
    }

    public final void dispose() {
        Object object0 = this.disposableHandleOrSegment;
        l0 l00 = null;
        if(object0 instanceof K) {
            ((K)object0).onCancellation(this.indexInSegment, null, this.e.getContext());
            return;
        }
        if(object0 instanceof l0) {
            l00 = (l0)object0;
        }
        if(l00 != null) {
            l00.dispose();
        }
    }

    public final Object invokeBlock(Object object0, d d0) {
        Object object1 = this.d;
        if(this.c == p.getPARAM_CLAUSE_0()) {
            A.checkNotNull(object1, "null cannot be cast to non-null type kotlin.coroutines.SuspendFunction0<R of kotlinx.coroutines.selects.SelectImplementation>");
            return ((U7.l)object1).invoke(d0);
        }
        A.checkNotNull(object1, "null cannot be cast to non-null type kotlin.coroutines.SuspendFunction1<kotlin.Any?, R of kotlinx.coroutines.selects.SelectImplementation>");
        return ((U7.p)object1).invoke(object0, d0);
    }

    public final Object processResult(Object object0) {
        return this.b.invoke(this.clauseObject, this.c, object0);
    }

    public final boolean tryRegisterAsWaiter(m m0) {
        this.a.invoke(this.clauseObject, m0, this.c);
        return m0.f == p.access$getNO_RESULT$p();
    }
}

