package kotlinx.coroutines.selects;

import O7.f;
import U7.l;
import kotlin.Result;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.L;
import kotlinx.coroutines.r;

public abstract class q {
    public static final void access$resumeUndispatched(r r0, Object object0) {
        L l0 = (L)r0.getContext().get(L.Key);
        if(l0 != null) {
            r0.resumeUndispatched(l0, object0);
            return;
        }
        r0.resumeWith(object0);
    }

    public static final void access$resumeUndispatchedWithException(r r0, Throwable throwable0) {
        L l0 = (L)r0.getContext().get(L.Key);
        if(l0 != null) {
            r0.resumeUndispatchedWithException(l0, throwable0);
            return;
        }
        r0.resumeWith(Result.constructor-impl(kotlin.r.createFailure(throwable0)));
    }

    public static final Object selectOld(l l0, d d0) {
        SelectBuilderImpl selectBuilderImpl0 = new SelectBuilderImpl(d0);
        try {
            l0.invoke(selectBuilderImpl0);
        }
        catch(Throwable throwable0) {
            selectBuilderImpl0.handleBuilderException(throwable0);
        }
        Object object0 = selectBuilderImpl0.getResult();
        if(object0 == a.getCOROUTINE_SUSPENDED()) {
            f.probeCoroutineSuspended(d0);
        }
        return object0;
    }

    public static final Object selectUnbiasedOld(l l0, d d0) {
        UnbiasedSelectBuilderImpl unbiasedSelectBuilderImpl0 = new UnbiasedSelectBuilderImpl(d0);
        try {
            l0.invoke(unbiasedSelectBuilderImpl0);
        }
        catch(Throwable throwable0) {
            unbiasedSelectBuilderImpl0.handleBuilderException(throwable0);
        }
        Object object0 = unbiasedSelectBuilderImpl0.initSelectResult();
        if(object0 == a.getCOROUTINE_SUSPENDED()) {
            f.probeCoroutineSuspended(d0);
        }
        return object0;
    }
}

